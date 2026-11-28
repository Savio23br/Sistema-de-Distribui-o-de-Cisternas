import auth.AuthService;
import chamados.ChamadoAbastecimento;
import comunidade.Cisterna;
import comunidade.Comunidade;
import database.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.Scanner;
import logistica.Rota;
import logistica.Veiculo;
import monitoramento.Alerta;
import monitoramento.SensorIoT;
import usuarios.LiderComunitario;
import usuarios.Morador;
import usuarios.MotoristaCarroPipa;
import usuarios.Usuario;

public class Main {

    public static void main(String[] args) {
        DatabaseManager.inicializarBanco();
        Scanner scanner = new Scanner(System.in);
        AuthService authService = new AuthService();

        Usuario usuarioLogado = null;
        while (usuarioLogado == null) {
            System.out.println("=== ACESSO AO SISTEMA ===");
            System.out.println("1. Fazer login");
            System.out.println("2. Cadastrar novo usuario");
            System.out.print("Escolha uma opcao: ");
            String escolha = scanner.nextLine().trim();

            if ("1".equals(escolha)) {
                usuarioLogado = realizarLogin(scanner, authService);
            } else if ("2".equals(escolha)) {
                cadastrarUsuario(scanner, authService);
            } else {
                System.out.println("Opcao invalida.");
            }
        }

        executarSistema(scanner, usuarioLogado);
        scanner.close();
    }

    private static Usuario realizarLogin(Scanner scanner, AuthService authService) {
        System.out.println("=== LOGIN ===");
        System.out.print("Login: ");
        String login = scanner.nextLine().trim();
        System.out.print("Senha: ");
        String senha = scanner.nextLine().trim();

        Usuario usuario = authService.autenticar(login, senha);
        if (usuario == null) {
            System.out.println("Credenciais invalidas ou usuario inexistente.");
        }
        return usuario;
    }

    private static void cadastrarUsuario(Scanner scanner, AuthService authService) {
        boolean cadastrado = false;
        while (!cadastrado) {
            System.out.println("=== CADASTRO ===");
            System.out.print("Nome: ");
            String nome = scanner.nextLine().trim();
            System.out.print("Telefone: ");
            String telefone = scanner.nextLine().trim();
            System.out.println("Perfil (1 - Morador, 2 - LiderComunitario, 3 - MotoristaCarroPipa): ");
            String opcaoPerfil = scanner.nextLine().trim();

            String perfil;
            String extraInfo = "";
            if ("1".equals(opcaoPerfil)) {
                perfil = "Morador";
                System.out.print("Endereco: ");
                extraInfo = scanner.nextLine().trim();
            } else if ("2".equals(opcaoPerfil)) {
                perfil = "LiderComunitario";
            } else if ("3".equals(opcaoPerfil)) {
                perfil = "MotoristaCarroPipa";
                System.out.print("CNH: ");
                extraInfo = scanner.nextLine().trim();
            } else {
                System.out.println("Perfil invalido.");
                continue;
            }

            System.out.print("Login: ");
            String login = scanner.nextLine().trim();
            System.out.print("Senha: ");
            String senha = scanner.nextLine().trim();

            if (login.isEmpty() || senha.isEmpty() || nome.isEmpty()) {
                System.out.println("Nome, login e senha sao obrigatorios.");
                continue;
            }

            cadastrado = authService.cadastrar(login, senha, perfil, nome, telefone, extraInfo);
            if (!cadastrado) {
                System.out.println("Nao foi possivel cadastrar. Login ja pode existir ou dados estao invalidos.");
            } else {
                System.out.println("Cadastro realizado com sucesso. Agora faca login.");
            }
        }
    }

    private static void executarSistema(Scanner scanner, Usuario usuario) {
        Comunidade comunidade = carregarOuCriarComunidade(scanner);
        Cisterna cisterna = carregarOuCriarCisterna(scanner, comunidade);
        if (usuario instanceof Morador) {
            comunidade.adicionarMorador((Morador) usuario);
        }

        SensorIoT sensor = new SensorIoT(1, "Ultrassonico-v1", true, cisterna);
        Rota rota = new Rota(1, "ATIVA");
        Veiculo veiculo = carregarUltimoVeiculoDb();
        if (veiculo != null) {
            rota.setVeiculo(veiculo);
        }
        carregarChamadosNaRota(rota, cisterna);

        int opcao = -1;
        while (opcao != 0) {
            usuario.exibirMenu();
            System.out.print("Escolha uma opcao: ");
            String entrada = scanner.nextLine().trim();
            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcao = -1;
            }

            try {
                if (usuario instanceof Morador) {
                    Morador morador = (Morador) usuario;
                    if (opcao == 1) {
                        System.out.println("Nivel atual: " + morador.consultarNivel(cisterna) + " litros");
                    } else if (opcao == 2) {
                        System.out.println("Autonomia estimada: " + cisterna.calcularAutonomia() + " dias");
                    } else if (opcao == 3) {
                        criarChamado(scanner, rota, usuario, cisterna);
                    } else if (opcao != 0) {
                        System.out.println("Opcao invalida.");
                    }
                } else if (usuario instanceof LiderComunitario) {
                    LiderComunitario lider = (LiderComunitario) usuario;
                    if (opcao == 1) {
                        ChamadoAbastecimento c = selecionarChamado(scanner, rota);
                        if (c != null) {
                            lider.aprovarChamado(c);
                            atualizarChamadoDb(c, lider.getNome());
                            System.out.println("Chamado #" + c.getId() + " aprovado.");
                        }
                    } else if (opcao == 2) {
                        ChamadoAbastecimento c = selecionarChamado(scanner, rota);
                        if (c != null) {
                            System.out.print("Nova prioridade (inteiro): ");
                            int p = Integer.parseInt(scanner.nextLine().trim());
                            c.priorizar(p);
                            atualizarChamadoDb(c, null);
                            System.out.println("Prioridade do chamado #" + c.getId() + " atualizada para " + c.getPrioridade() + ".");
                        }
                    } else if (opcao == 3) {
                        ChamadoAbastecimento c = selecionarChamado(scanner, rota);
                        if (c != null) {
                            c.cancelar();
                            atualizarChamadoDb(c, null);
                            System.out.println("Chamado #" + c.getId() + " cancelado.");
                        }
                    } else if (opcao == 4) {
                        System.out.print("Simular leitura do sensor (litros): ");
                        double leitura = Double.parseDouble(scanner.nextLine().trim());
                        sensor.simularLeitura(leitura);
                        atualizarCisternaDb(cisterna);
                        if ("CRITICO".equals(cisterna.getStatus()) || "BAIXO".equals(cisterna.getStatus())) {
                            Alerta alerta = new Alerta(
                                Math.max(1, cisterna.getAlertas().size() + 1),
                                "Cisterna #" + cisterna.getId() + " em status " + cisterna.getStatus(),
                                cisterna.getStatus(),
                                LocalDateTime.now()
                            );
                            salvarAlertaDb(alerta);
                        }
                        System.out.println("Leitura aplicada. Nivel atual: " + cisterna.getNivelAtualLitros() + "L | Status: " + cisterna.getStatus());
                    } else if (opcao != 0) {
                        System.out.println("Opcao invalida.");
                    }
                } else if (usuario instanceof MotoristaCarroPipa) {
                    MotoristaCarroPipa motorista = (MotoristaCarroPipa) usuario;
                    if (opcao == 1) {
                        criarChamado(scanner, rota, usuario, cisterna);
                    } else if (opcao == 2) {
                        rota.ordenarPorPrioridade();
                        System.out.println("Rota ordenada por prioridade.");
                    } else if (opcao == 3) {
                        ChamadoAbastecimento c = selecionarChamado(scanner, rota);
                        if (c != null) {
                            rota.confirmarEntrega(c);
                            atualizarChamadoDb(c, motorista.getNome());
                            atualizarCisternaDb(cisterna);
                            System.out.println("Entrega confirmada para o chamado #" + c.getId() + ". Nivel da cisterna: " + cisterna.getNivelAtualLitros() + "L.");
                        }
                    } else if (opcao == 4) {
                        System.out.print("Placa do veiculo: ");
                        String placa = scanner.nextLine().trim();
                        System.out.print("Capacidade em litros: ");
                        double cap = Double.parseDouble(scanner.nextLine().trim());
                        veiculo = new Veiculo(placa, cap);
                        rota.setVeiculo(veiculo);
                        salvarVeiculoDb(veiculo);
                        System.out.print("Volume a verificar: ");
                        double vol = Double.parseDouble(scanner.nextLine().trim());
                        System.out.println("Capacidade suficiente: " + veiculo.verificarCapacidade(vol));
                    } else if (opcao != 0) {
                        System.out.println("Opcao invalida.");
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor numerico invalido.");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Operacao bloqueada: " + e.getMessage());
            }
        }
    }

    private static Comunidade carregarOuCriarComunidade(Scanner scanner) {
        String sqlSelect = "SELECT id, nome, municipio FROM comunidades LIMIT 1";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlSelect);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return new Comunidade(rs.getInt("id"), rs.getString("nome"), rs.getString("municipio"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar comunidade: " + e.getMessage());
        }

        System.out.print("Nome da comunidade: ");
        String nome = scanner.nextLine().trim();
        System.out.print("Municipio: ");
        String municipio = scanner.nextLine().trim();

        String sqlInsert = "INSERT INTO comunidades (nome, municipio) VALUES (?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, nome);
            pstmt.setString(2, municipio);
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                int id = keys.next() ? keys.getInt(1) : 1;
                return new Comunidade(id, nome, municipio);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir comunidade: " + e.getMessage());
            return new Comunidade(1, nome, municipio);
        }
    }

    private static Cisterna carregarOuCriarCisterna(Scanner scanner, Comunidade comunidade) {
        String sqlSelect = "SELECT id, capacidade_litros, nivel_atual_litros, status FROM cisternas LIMIT 1";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlSelect);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                Cisterna c = new Cisterna(
                    rs.getInt("id"),
                    rs.getDouble("capacidade_litros"),
                    rs.getDouble("nivel_atual_litros"),
                    rs.getString("status")
                );
                comunidade.adicionarCisterna(c);
                return c;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao consultar cisterna: " + e.getMessage());
        }

        System.out.print("Capacidade da cisterna (litros): ");
        double cap = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Nivel atual da cisterna (litros): ");
        double nivel = Double.parseDouble(scanner.nextLine().trim());
        String status = "NORMAL";

        String sqlInsert = "INSERT INTO cisternas (comunidade_id, capacidade_litros, nivel_atual_litros, status) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sqlInsert, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, comunidade.getId());
            pstmt.setDouble(2, cap);
            pstmt.setDouble(3, nivel);
            pstmt.setString(4, status);
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                int id = keys.next() ? keys.getInt(1) : 1;
                Cisterna c = new Cisterna(id, cap, nivel, status);
                comunidade.adicionarCisterna(c);
                return c;
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir cisterna: " + e.getMessage());
            Cisterna c = new Cisterna(1, cap, nivel, status);
            comunidade.adicionarCisterna(c);
            return c;
        }
    }

    private static Veiculo carregarUltimoVeiculoDb() {
        String sql = "SELECT placa, capacidade_litros FROM veiculos ORDER BY id DESC LIMIT 1";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return new Veiculo(rs.getString("placa"), rs.getDouble("capacidade_litros"));
            }
        } catch (SQLException e) {
            System.err.println("Erro ao carregar veiculo: " + e.getMessage());
        }
        return null;
    }

    private static void carregarChamadosNaRota(Rota rota, Cisterna cisterna) {
        String sql = "SELECT id, volume_solicitado, prioridade, status FROM chamados ORDER BY id ASC";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("id");
                double vol = rs.getDouble("volume_solicitado");
                int prio = rs.getInt("prioridade");
                String status = rs.getString("status");
                ChamadoAbastecimento c = new ChamadoAbastecimento(id, vol, prio, status, null, cisterna);
                if (!"CANCELADO".equalsIgnoreCase(status) && !"ENTREGUE".equalsIgnoreCase(status)) {
                    rota.adicionarChamado(c);
                } else {
                    rota.getChamados().add(c);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao carregar chamados: " + e.getMessage());
        }
    }

    private static void atualizarCisternaDb(Cisterna c) {
        String sql = "UPDATE cisternas SET nivel_atual_litros = ?, status = ? WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, c.getNivelAtualLitros());
            pstmt.setString(2, c.getStatus());
            pstmt.setInt(3, c.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar cisterna: " + e.getMessage());
        }
    }

    private static void criarChamado(Scanner scanner, Rota rota, Usuario usuario, Cisterna cisterna) {
        System.out.print("Volume solicitado (litros): ");
        double vol = Double.parseDouble(scanner.nextLine().trim());
        System.out.print("Prioridade (inteiro): ");
        int prio = Integer.parseInt(scanner.nextLine().trim());
        String status = "PENDENTE";

        String sql = "INSERT INTO chamados (volume_solicitado, prioridade, status) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
            pstmt.setDouble(1, vol);
            pstmt.setInt(2, prio);
            pstmt.setString(3, status);
            pstmt.executeUpdate();
            try (ResultSet keys = pstmt.getGeneratedKeys()) {
                int id = keys.next() ? keys.getInt(1) : rota.getChamados().size() + 1;
                Morador solicitante = usuario instanceof Morador ? (Morador) usuario : null;
                ChamadoAbastecimento chamado = new ChamadoAbastecimento(id, vol, prio, status, solicitante, cisterna);
                rota.adicionarChamado(chamado);
                System.out.println("Chamado #" + id + " criado com sucesso (status: " + status + ").");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao salvar chamado: " + e.getMessage());
        }
    }

    private static ChamadoAbastecimento selecionarChamado(Scanner scanner, Rota rota) {
        if (rota.getChamados().isEmpty()) {
            System.out.println("Nenhum chamado na rota.");
            return null;
        }
        for (ChamadoAbastecimento c : rota.getChamados()) {
            System.out.println("ID: " + c.getId() + " | Vol: " + c.getVolumeSolicitado() + " | Prio: " + c.getPrioridade() + " | Status: " + c.getStatus());
        }
        System.out.print("Informe o ID do chamado: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        for (ChamadoAbastecimento c : rota.getChamados()) {
            if (c.getId() == id) {
                return c;
            }
        }
        System.out.println("Chamado nao encontrado.");
        return null;
    }

    private static void atualizarChamadoDb(ChamadoAbastecimento c, String responsavel) {
        String sql = "UPDATE chamados SET prioridade = ?, status = ?, aprovado_por = COALESCE(?, aprovado_por) WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, c.getPrioridade());
            pstmt.setString(2, c.getStatus());
            pstmt.setString(3, responsavel);
            pstmt.setInt(4, c.getId());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar chamado: " + e.getMessage());
        }
    }

    private static void salvarVeiculoDb(Veiculo v) {
        String sql = "INSERT OR IGNORE INTO veiculos (placa, capacidade_litros) VALUES (?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, v.getPlaca());
            pstmt.setDouble(2, v.getCapacidadeLitros());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao salvar veiculo: " + e.getMessage());
        }
    }

    private static void salvarAlertaDb(Alerta a) {
        String sql = "INSERT INTO alertas (mensagem, nivel_criticidade, data_hora) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, a.getMensagem());
            pstmt.setString(2, a.getNivelCriticidade());
            pstmt.setString(3, a.getDataHora().toString());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Erro ao salvar alerta: " + e.getMessage());
        }
    }
}