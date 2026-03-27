package eventos.servlets;

import eventos.Evento; // Asegúrate que coincida con tu entidad generada
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet(name = "TestServlet", urlPatterns = {"/TestServlet"})
public class TestServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        
        // Conexión usando la Unidad de Persistencia que creaste
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("EventosPU");
        EntityManager em = emf.createEntityManager();
        
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html><html><body>");
            out.println("<h1>Lista de Eventos en la Base de Datos</h1>");
            
            // Consulta JPA (JPQL)
            List<Evento> lista = em.createQuery("SELECT e FROM Evento e", Evento.class).getResultList();
            
            if (lista.isEmpty()) {
                out.println("<p>No hay eventos registrados aún.</p>");
            } else {
                out.println("<ul>");
                for (Evento e : lista) {
                    out.println("<li>" + e.getNombre() + " - " + e.getCiudad() + "</li>");
                }
                out.println("</ul>");
            }
            out.println("</body></html>");
        } finally {
            em.close();
            emf.close();
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}