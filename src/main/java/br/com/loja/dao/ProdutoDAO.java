package br.com.loja.dao;
import br.com.loja.config.ConnectionFactory;
import br.com.loja.model.Produto;
import java.sql.*;
import java.util.*;

public class ProdutoDAO {
    public List<Produto> listar() throws SQLException {
        String sql = "SELECT id, nome, descricao, preco FROM produto WHERE ativo ORDER BY id";
        try (Connection c = ConnectionFactory.getConnection();
             PreparedStatement ps = c.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            List<Produto> lista = new ArrayList<>();
            while (rs.next()) lista.add(new Produto(rs.getInt("id"), rs.getString("nome"),
                    rs.getString("descricao"), rs.getBigDecimal("preco")));
            return lista;
        }
    }
    public Produto buscar(int id) throws SQLException {
        return listar().stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}
