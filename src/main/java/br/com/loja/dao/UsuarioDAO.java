package br.com.loja.dao;
import br.com.loja.config.*;
import br.com.loja.model.Usuario;
import java.sql.*;

public class UsuarioDAO {
    public Usuario autenticar(String email, String senha) throws SQLException {
        String sql = "SELECT id, nome, email FROM usuario WHERE email = ? AND senha = ? AND ativo";
        try (Connection c = ConnectionFactory.getConnection(); PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, PasswordUtil.hash(senha));
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new Usuario(rs.getInt("id"), rs.getString("nome"), rs.getString("email")) : null;
            }
        }
    }
}
