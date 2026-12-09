<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<h2>Carrinho</h2>
<c:choose>
<c:when test="${sessionScope.carrinho.vazio}"><p>Seu carrinho está vazio.</p></c:when>
<c:otherwise>
<section class="card">
    <table>
        <thead><tr><th>Produto</th><th>Quantidade</th><th>Preço</th><th>Subtotal</th><th></th></tr></thead>
        <tbody>
        <c:forEach var="i" items="${sessionScope.carrinho.itens}">
            <tr>
                <td><c:out value="${i.produto.nome}" /></td>
                <td>${i.quantidade}</td>
                <td><fmt:formatNumber value="${i.produto.preco}" type="currency" /></td>
                <td><fmt:formatNumber value="${i.subtotal}" type="currency" /></td>
                <td><form action="${ctx}/carrinho/remover" method="post">
                    <input type="hidden" name="id" value="${i.produto.id}"><button class="btn">Remover</button>
                </form></td>
            </tr>
        </c:forEach>
        </tbody>
    </table>
    <p><strong>Total:</strong> <fmt:formatNumber value="${sessionScope.carrinho.total}" type="currency" /></p>
</section>
<a class="btn btn-primario" href="${ctx}/checkout">Finalizar compra</a>
</c:otherwise>
</c:choose>
<%@ include file="/WEB-INF/views/base.jspf" %>
