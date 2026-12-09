package br.com.loja.servlet;
import br.com.loja.dao.*;
import br.com.loja.model.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet({"/carrinho", "/carrinho/*"})
public class CarrinhoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/carrinho.jsp").forward(req, res);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        Carrinho carrinho = (Carrinho) req.getSession().getAttribute("carrinho");
        try {
            int id = Integer.parseInt(req.getParameter("id"));
            if ("/adicionar".equals(req.getPathInfo())) {
                Produto p = new ProdutoDAO().buscar(id);
                if (p != null) carrinho.adicionar(p);
            } else if ("/remover".equals(req.getPathInfo())) {
                carrinho.remover(id);
            }
        } catch (NumberFormatException e) {
            res.sendError(400);
            return;
        } catch (SQLException e) { throw new ServletException(e); }
        res.sendRedirect(req.getContextPath() + "/carrinho");
    }
}
