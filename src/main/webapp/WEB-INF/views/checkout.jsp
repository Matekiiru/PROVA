<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<h2>Finalizar pedido</h2>
<p>Confira os dados antes de confirmar a compra.</p>
<p class="erro">${erro}</p>
<section class="card">
    <h3>Cliente</h3>
    <p><strong>Nome:</strong> <c:out value="${sessionScope.usuarioLogado.nome}" /></p>
    <p><strong>E-mail:</strong> <c:out value="${sessionScope.usuarioLogado.email}" /></p>
</section>
<section class="card">
    <h3>Itens do pedido</h3>
    <table>
        <thead><tr><th>Produto</th><th>Quantidade</th><th>Preço</th><th>Subtotal</th></tr></thead>
        <tbody>
        <c:forEach var="i" items="${sessionScope.carrinho.itens}">
            <tr>
                <td><c:out value="${i.produto.nome}" /></td>
                <td>${i.quantidade}</td>
                <td><fmt:formatNumber value="${i.produto.preco}" type="currency" /></td>
                <td><fmt:formatNumber value="${i.subtotal}" type="currency" /></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <p><strong>Total do pedido:</strong> <fmt:formatNumber value="${sessionScope.carrinho.total}" type="currency" /></p>
</section>
<form action="${ctx}/pedidos" method="post">
    <button class="btn btn-primario" type="submit">Confirmar pedido</button>
</form>
<p><a href="${ctx}/carrinho">Voltar ao carrinho</a></p>
<%@ include file="/WEB-INF/views/base.jspf" %>
