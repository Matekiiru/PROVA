<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/WEB-INF/views/topo.jspf" %>
<h2>Entrar</h2>
<p class="erro">${erro}</p>
<form class="card" action="${ctx}/login" method="post">
    <p><label>E-mail <input type="email" name="email" required></label></p>
    <p><label>Senha <input type="password" name="senha" required></label></p>
    <button class="btn btn-primario" type="submit">Entrar</button>
</form>
<%@ include file="/WEB-INF/views/base.jspf" %>
