package br.com.loja.listener;
import java.util.concurrent.atomic.AtomicInteger;
import javax.servlet.http.*;

public class SessaoListener implements HttpSessionListener {
    // AtomicInteger: contador seguro com várias requisições simultâneas
    private final AtomicInteger total = new AtomicInteger();

    public void sessionCreated(HttpSessionEvent e) {
        total.incrementAndGet();
        publicar(e);
    }
    public void sessionDestroyed(HttpSessionEvent e) {
        total.decrementAndGet();
        publicar(e);
    }
    private void publicar(HttpSessionEvent e) {
        e.getSession().getServletContext().setAttribute("sessoesAtivas", total);
    }
}
