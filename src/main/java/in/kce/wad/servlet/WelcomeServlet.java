
package in.kce.wad.servlet;

import java.io.*;
import java.util.List;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;

@WebServlet("/WelcomeServlet")
public class WelcomeServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("username") == null) {
            response.sendRedirect("login.html");
            return;
        }

        if ("true".equals(request.getParameter("logout"))) {
            session.invalidate();
            response.sendRedirect("login.html");
            return;
        }

        String username = (String) session.getAttribute("username");

        UserDAO dao = new UserDAO();
        List<User> users = dao.getAllUsers();

        out.println("<html><head>");
        out.println("<title>Bus Transport Dashboard</title>");

        out.println("<style>");
        out.println("body { background:#eef1f7; font-family:Arial; }");
        out.println(".container { background:white; width:85%; margin:50px auto; padding:25px; border-radius:10px; }");
        out.println("h2 { text-align:center; color:#28536b; }");
        out.println("table { width:100%; border-collapse:collapse; margin-top:20px; }");
        out.println("th { background:#285b7a; color:white; padding:14px; }");
        out.println("td { text-align:center; padding:12px; border:1px solid #ddd; }");
        out.println("a { color:#285b7a; }");
        out.println("</style>");

        out.println("</head><body>");

        out.println("<div class='container'>");

        out.println("<h2>Welcome, " + username + "!</h2>");

        out.println("<h3>Bus Transport Dashboard</h3>");
        out.println("<p>Registered User Details</p>");

        out.println("<table>");
        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Username</th>");
        out.println("<th>Email</th>");
        out.println("</tr>");

        for (User u : users) {
            out.println("<tr>");
            out.println("<td>" + u.getId() + "</td>");
            out.println("<td>" + u.getUsername() + "</td>");
            out.println("<td>" + u.getEmail() + "</td>");
            out.println("</tr>");
        }

        out.println("</table>");

        out.println("<br><a href='WelcomeServlet?logout=true'>Logout</a>");

        out.println("<hr>");
        out.println("Register Number: 721225ITDA13");
        out.println("<br>Server Time: " + new java.util.Date());

        out.println("</div>");
        out.println("</body></html>");
    }
}