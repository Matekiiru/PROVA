package br.com.loja.servlet;
import br.com.loja.dao.*;
import br.com.loja.model.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, res);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String email = req.getParameter("email"), senha = req.getParameter("senha");
        try {
            Usuario u = email == null || senha == null ? null : new UsuarioDAO().autenticar(email.trim(), senha);
            if (u == null) {
                req.setAttribute("erro", "E-mail ou senha inválidos.");
                doGet(req, res);
                return;
            }
            HttpSession s = req.getSession();
            req.changeSessionId();
            s.setAttribute("usuarioLogado", u);
            s.setAttribute("carrinho", new Carrinho());
            res.sendRedirect(req.getContextPath() + "/");
        } catch (SQLException e) { throw new ServletException(e); }
    }
}
