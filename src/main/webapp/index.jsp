<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<c:choose>
    <c:when test="${not empty sessionScope.usuarioLogado}">
        <h2>Olá, <c:out value="${sessionScope.usuarioLogado.nome}" /></h2>
    </c:when>
    <c:otherwise><h2>Bem-vindo à Loja Web</h2><p>Faça login para comprar.</p></c:otherwise>
</c:choose>
<section class="card">
    <h3>Nossos produtos</h3>
    <a class="btn btn-primario" href="${ctx}/produtos">Ver produtos</a>
</section>
<%@ include file="/WEB-INF/views/base.jspf" %>
