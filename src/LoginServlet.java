import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        AppLogger.log("login servlet opened");
        response.setContentType("text/html");

        try {

            // 👇 Get form data
            String username = request.getParameter("username");
            String password = request.getParameter("password");

            // 👇 DB connection
            Connection con = DBConnection.getConnection();

            // 👇 Query
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?"
            );

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // ✔ login success
                HttpSession session = request.getSession();
                session.setAttribute("user", username);

                response.sendRedirect("DashboardServlet");
            } else {
                // login fail
                response.getWriter().println("Invalid username or password!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(e.toString());
        }
    }
}