
package in.kce.wad.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import in.kce.wad.dao.UserDAO;
import in.kce.wad.model.User;
import in.kce.wad.util.Page;

@WebServlet("/SignupServlet")
public class SignupServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            User u = new User();
            u.setUsername(req.getParameter("username"));
            u.setPassword(req.getParameter("password"));
            u.setEmail(req.getParameter("email"));

            boolean ok = new UserDAO().register(u);

            out.println(ok ? "<h2>Sign-up successful</h2><a href='login.html'>Login</a>"
                           : "<h2>Username already exists</h2><a href='signup.html'>Try again</a>");
        } catch (Exception e) {
            e.printStackTrace();
            out.println("<h2>Error</h2><pre>" + Page.esc(String.valueOf(e.getCause())) + "</pre>");
        }
        out.println(Page.footer());
    }
}