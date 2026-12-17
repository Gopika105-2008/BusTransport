
package in.kce.wad.servlet;

import java.io.*;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import in.kce.wad.dao.UserDAO;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws IOException {

        response.setContentType("text/html");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAO();

        if (dao.login(username, password)) {

            HttpSession session = request.getSession();

            session.setAttribute("username", username);

            response.sendRedirect("WelcomeServlet");

        } else {

            PrintWriter out = response.getWriter();

            out.println("<html><body>");

            out.println("<h2>Login</h2>");

            out.println("<p style='color:red;'>");
            out.println("Invalid username or password!");
            out.println("</p>");

            out.println("<form action='LoginServlet' method='post'>");

            out.println("Username: ");
            out.println("<input type='text' name='username' required><br><br>");

            out.println("Password: ");
            out.println("<input type='password' name='password' required><br><br>");

            out.println("<input type='submit' value='Login'>");

            out.println("</form>");

            out.println("<hr>");

            out.println("Register Number: YOUR_REGISTER_NUMBER");

            out.println("<br>Server Time: " + new java.util.Date());

            out.println("</body></html>");
        }
    }
}
