package br.com.loja.config;
import java.sql.*;

public class ConnectionFactory {
    public static Connection getConnection() throws SQLException {
        try { Class.forName("org.postgresql.Driver"); }
        catch (ClassNotFoundException e) { throw new SQLException(e); }
        return DriverManager.getConnection(
            env("DB_URL", "jdbc:postgresql://localhost:5432/loja_web"),
            env("DB_USER", "loja"), env("DB_PASSWORD", "loja123"));
    }
    private static String env(String key, String padrao) {
        String v = System.getenv(key);
        return v == null || v.isEmpty() ? padrao : v;
    }
}
