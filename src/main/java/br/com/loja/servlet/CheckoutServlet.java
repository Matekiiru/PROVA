package br.com.loja.servlet;
import br.com.loja.dao.*;
import br.com.loja.model.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Carrinho c = (Carrinho) req.getSession().getAttribute("carrinho");
        if (c.isVazio()) res.sendRedirect(req.getContextPath() + "/carrinho");
        else req.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(req, res);
    }
}
