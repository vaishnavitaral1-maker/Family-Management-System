import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class UpdateMemberServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try {

            // ✅ Session check (optional security)
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                response.sendRedirect("login.html");
                return;
            }

            String user = (String) session.getAttribute("user");

            // ✅ DB connection
            Connection con = DBConnection.getConnection();

            // ✅ Get form data
            int id = Integer.parseInt(request.getParameter("id"));
            String name = request.getParameter("name");
            int age = Integer.parseInt(request.getParameter("age"));

            // ✅ Update query
            PreparedStatement ps = con.prepareStatement(
                "UPDATE members SET name=?, age=? WHERE id=?"
            );

            ps.setString(1, name);
            ps.setInt(2, age);
            ps.setInt(3, id);

            int i = ps.executeUpdate();

            PrintWriter out = response.getWriter();

            if (i > 0) {
                out.println("Member updated successfully!");
            } else {
                out.println("Update failed!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}