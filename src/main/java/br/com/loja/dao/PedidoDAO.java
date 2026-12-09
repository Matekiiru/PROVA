package br.com.loja.dao;
import br.com.loja.config.ConnectionFactory;
import br.com.loja.model.Carrinho;
import java.sql.*;

public class PedidoDAO {
    /** Grava pedido e itens em uma única transação. */
    public int salvar(int usuarioId, Carrinho carrinho) throws SQLException {
        try (Connection c = ConnectionFactory.getConnection()) {
            c.setAutoCommit(false);
            try {
                int pedidoId;
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO pedido (usuario_id, total) VALUES (?, ?) RETURNING id")) {
                    ps.setInt(1, usuarioId);
                    ps.setBigDecimal(2, carrinho.getTotal());
                    try (ResultSet rs = ps.executeQuery()) { rs.next(); pedidoId = rs.getInt(1); }
                }
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO pedido_item (pedido_id, produto_id, quantidade, preco_unitario) VALUES (?, ?, ?, ?)")) {
                    for (Carrinho.Item i : carrinho.getItens()) {
                        ps.setInt(1, pedidoId);
                        ps.setInt(2, i.getProduto().getId());
                        ps.setInt(3, i.getQuantidade());
                        ps.setBigDecimal(4, i.getProduto().getPreco());
                        ps.addBatch();
                    }
                    ps.executeBatch();
                }
                c.commit();
                return pedidoId;
            } catch (SQLException | RuntimeException e) {
                c.rollback();
                throw e;
            }
        }
    }
}
