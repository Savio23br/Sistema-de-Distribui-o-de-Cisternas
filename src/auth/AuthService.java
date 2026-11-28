package auth;

import database.DatabaseManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import usuarios.LiderComunitario;
import usuarios.Morador;
import usuarios.MotoristaCarroPipa;
import usuarios.Usuario;

public class AuthService {

    public boolean cadastrar(String login, String senha, String perfil, String nome, String telefone, String extraInfo) {
        if (login == null || login.isBlank()
                || senha == null || senha.isBlank()
                || perfil == null || perfil.isBlank()
                || nome == null || nome.isBlank()
                || telefone == null || telefone.isBlank()) {
            return false;
        }

        String perfilLimpo = perfil.trim();
        if (("Morador".equals(perfilLimpo) || "MotoristaCarroPipa".equals(perfilLimpo))
                && (extraInfo == null || extraInfo.isBlank())) {
            return false;
        }

        String sql = "INSERT INTO credenciais (login, senha, perfil, nome, telefone, ativo, extra_info) VALUES (?, ?, ?, ?, ?, 1, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, login.trim());
            pstmt.setString(2, senha);
            pstmt.setString(3, perfilLimpo);
            pstmt.setString(4, nome.trim());
            pstmt.setString(5, telefone.trim());
            pstmt.setString(6, extraInfo != null ? extraInfo.trim() : null);
            pstmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Erro ao cadastrar usuário: " + e.getMessage());
            return false;
        }
    }

    public Usuario autenticar(String login, String senha) {
        if (login == null || login.isBlank() || senha == null || senha.isBlank()) {
            return null;
        }

        String sql = "SELECT id, perfil, nome, telefone, ativo, extra_info FROM credenciais WHERE login = ? AND senha = ? AND ativo = 1";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, login.trim());
            pstmt.setString(2, senha);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt("id");
                    String perfil = rs.getString("perfil");
                    String nome = rs.getString("nome");
                    String telefone = rs.getString("telefone");
                    boolean ativo = rs.getInt("ativo") == 1;
                    String extra = rs.getString("extra_info");

                    if (id <= 0 || perfil == null) {
                        return null;
                    }

                    switch (perfil) {
                        case "Morador":
                            return new Morador(id, nome, telefone, ativo, extra);
                        case "LiderComunitario":
                            return new LiderComunitario(id, nome, telefone, ativo);
                        case "MotoristaCarroPipa":
                            return new MotoristaCarroPipa(id, nome, telefone, ativo, extra);
                        default:
                            return null;
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao autenticar usuário: " + e.getMessage());
        }
        return null;
    }
}