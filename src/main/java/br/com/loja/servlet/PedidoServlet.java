package br.com.loja.servlet;
import br.com.loja.dao.*;
import br.com.loja.model.*;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/pedidos")
public class PedidoServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/pedidos.jsp").forward(req, res);
    }
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession s = req.getSession();
        Usuario u = (Usuario) s.getAttribute("usuarioLogado");
        Carrinho c = (Carrinho) s.getAttribute("carrinho");
        synchronized (c) {
            if (c.isVazio()) {
                res.sendRedirect(req.getContextPath() + "/carrinho");
                return;
            }
            try {
                s.setAttribute("ultimoPedido", new PedidoDAO().salvar(u.getId(), c));
                c.limpar(); // somente após o commit
            } catch (SQLException e) {
                log("Erro ao gravar pedido", e);
                req.setAttribute("erro", "Não foi possível gravar o pedido. Seu carrinho foi preservado.");
                req.getRequestDispatcher("/WEB-INF/views/checkout.jsp").forward(req, res);
                return;
            }
        }
        res.sendRedirect(req.getContextPath() + "/pedidos");
    }
}
