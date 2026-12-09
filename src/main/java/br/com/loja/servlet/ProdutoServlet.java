package br.com.loja.servlet;
import br.com.loja.dao.*;
import br.com.loja.model.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/produtos")
public class ProdutoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try { req.setAttribute("produtos", new ProdutoDAO().listar()); }
        catch (SQLException e) { throw new ServletException(e); }
        req.getRequestDispatcher("/WEB-INF/views/produtos.jsp").forward(req, res);
    }
}
