package br.com.loja.listener;
import br.com.loja.config.ConnectionFactory;
import java.sql.Connection;
import java.time.*;
import java.time.format.DateTimeFormatter;
import javax.servlet.*;

public class AplicacaoListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent e) {
        ServletContext ctx = e.getServletContext();
        ctx.setAttribute("inicioAplicacao", LocalDateTime.now(ZoneId.of("America/Araguaina"))
                .format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        try (Connection c = ConnectionFactory.getConnection()) {
            ctx.log("Conexao com PostgreSQL OK");
        } catch (Exception ex) {
            ctx.log("Falha ao conectar no PostgreSQL", ex);
        }
    }
}
