<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<h2>Produtos</h2>
<c:forEach var="p" items="${produtos}">
    <section class="card">
        <h3><c:out value="${p.nome}" /></h3>
        <p><c:out value="${p.descricao}" /></p>
        <p><strong><fmt:formatNumber value="${p.preco}" type="currency" /></strong></p>
        <form action="${ctx}/carrinho/adicionar" method="post">
            <input type="hidden" name="id" value="${p.id}">
            <button class="btn btn-primario">Adicionar ao carrinho</button>
        </form>
    </section>
</c:forEach>
<%@ include file="/WEB-INF/views/base.jspf" %>
