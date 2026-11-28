import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.concurrent.CopyOnWriteArrayList;

@WebServlet("/patients")
public class PatientServlet extends HttpServlet {
    private final CopyOnWriteArrayList<String> patients = new CopyOnWriteArrayList<>();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        out.println("<h2>Transport Mangement System</h2>");
        out.println("<form method='post'>");
        out.println("Patient name: <input name='name' required>");
        out.println("<button type='submit'>Register</button></form>");
        out.println("<h3>Vehicle</h3><ul>");
        for (String name : patients) {
            out.println("<li>" + escapeHtml(name) + "</li>");
        }
        out.println("</ul>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        String name = request.getParameter("name");
        if (name != null && !name.trim().isEmpty()) {
            patients.add(name.trim());
        }
        response.sendRedirect(request.getContextPath() + "/patients");
    }

    private String escapeHtml(String text) {
        return text.replace("&", "&amp;")
                   .replace("<", "&lt;")
                   .replace(">", "&gt;")
                   .replace("\"", "&quot;")
                   .replace("'", "&#39;");
    }
}
