<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<h2>Pedidos</h2>
<c:choose>
    <c:when test="${not empty sessionScope.ultimoPedido}"><p class="card">Pedido nº ${sessionScope.ultimoPedido} confirmado com sucesso!</p></c:when>
    <c:otherwise><p>Nenhum pedido confirmado nesta sessão.</p></c:otherwise>
</c:choose>
<%@ include file="/WEB-INF/views/base.jspf" %>
