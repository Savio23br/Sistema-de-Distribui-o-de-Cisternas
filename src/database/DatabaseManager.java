package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseManager {
    private static final String URL = "jdbc:sqlite:sistem.db";

    public static Connection getConnection() throws SQLException {
        Connection conn = DriverManager.getConnection(URL);
        try (Statement stmt = conn.createStatement()) {
            stmt.execute("PRAGMA foreign_keys = ON;");
        }
        return conn;
    }

    public static void inicializarBanco() {
        String sqlCredenciais = "CREATE TABLE IF NOT EXISTS credenciais (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "login TEXT UNIQUE NOT NULL," +
                "senha TEXT NOT NULL," +
                "perfil TEXT NOT NULL," +
                "nome TEXT NOT NULL," +
                "telefone TEXT NOT NULL," +
                "ativo INTEGER NOT NULL," +
                "extra_info TEXT" +
                ");";

        String sqlComunidades = "CREATE TABLE IF NOT EXISTS comunidades (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "nome TEXT NOT NULL," +
                "municipio TEXT NOT NULL" +
                ");";

        String sqlCisternas = "CREATE TABLE IF NOT EXISTS cisternas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "comunidade_id INTEGER," +
                "capacidade_litros REAL NOT NULL," +
                "nivel_atual_litros REAL NOT NULL," +
                "status TEXT NOT NULL," +
                "FOREIGN KEY (comunidade_id) REFERENCES comunidades(id)" +
                ");";

        String sqlVeiculos = "CREATE TABLE IF NOT EXISTS veiculos (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "placa TEXT UNIQUE NOT NULL," +
                "capacidade_litros REAL NOT NULL" +
                ");";

        String sqlRotas = "CREATE TABLE IF NOT EXISTS rotas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "status TEXT NOT NULL," +
                "veiculo_id INTEGER," +
                "FOREIGN KEY (veiculo_id) REFERENCES veiculos(id)" +
                ");";

        String sqlChamados = "CREATE TABLE IF NOT EXISTS chamados (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "volume_solicitado REAL NOT NULL," +
                "prioridade INTEGER NOT NULL," +
                "status TEXT NOT NULL," +
                "aprovado_por TEXT," +
                "solicitante_id INTEGER," +
                "cisterna_id INTEGER," +
                "rota_id INTEGER," +
                "FOREIGN KEY (solicitante_id) REFERENCES credenciais(id)," +
                "FOREIGN KEY (cisterna_id) REFERENCES cisternas(id)," +
                "FOREIGN KEY (rota_id) REFERENCES rotas(id)" +
                ");";

        String sqlAlertas = "CREATE TABLE IF NOT EXISTS alertas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "mensagem TEXT NOT NULL," +
                "nivel_criticidade TEXT NOT NULL," +
                "data_hora TEXT NOT NULL," +
                "cisterna_id INTEGER," +
                "FOREIGN KEY (cisterna_id) REFERENCES cisternas(id)" +
                ");";

        String sqlSensores = "CREATE TABLE IF NOT EXISTS sensores_iot (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "modelo TEXT NOT NULL," +
                "ativo INTEGER NOT NULL," +
                "cisterna_id INTEGER," +
                "FOREIGN KEY (cisterna_id) REFERENCES cisternas(id)" +
                ");";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlCredenciais);
            stmt.execute(sqlComunidades);
            stmt.execute(sqlCisternas);
            stmt.execute(sqlVeiculos);
            stmt.execute(sqlRotas);
            stmt.execute(sqlChamados);
            stmt.execute(sqlAlertas);
            stmt.execute(sqlSensores);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inicializar banco SQLite: " + e.getMessage(), e);
        }
    }
}