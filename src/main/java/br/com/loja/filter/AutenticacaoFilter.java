package br.com.loja.filter;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class AutenticacaoFilter implements Filter {
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req;
        HttpSession sessao = request.getSession(false);
        if (sessao != null && sessao.getAttribute("usuarioLogado") != null) {
            chain.doFilter(req, res);
        } else {
            ((HttpServletResponse) res).sendRedirect(request.getContextPath() + "/login");
        }
    }
}
