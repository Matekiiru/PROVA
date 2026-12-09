-- Conferir pedidos registrados
SELECT p.id, u.nome, p.data_hora, p.total
FROM pedido p JOIN usuario u ON u.id = p.usuario_id
ORDER BY p.id DESC;

-- Conferir os itens de cada pedido
SELECT pi.pedido_id, pr.nome, pi.quantidade, pi.preco_unitario,
       (pi.quantidade * pi.preco_unitario) AS subtotal
FROM pedido_item pi JOIN produto pr ON pr.id = pi.produto_id
ORDER BY pi.pedido_id DESC, pi.id;
