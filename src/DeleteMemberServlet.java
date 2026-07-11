import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DeleteMemberServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        try {

            // ✅ Session check (security)
            HttpSession session = request.getSession(false);
            if (session == null || session.getAttribute("user") == null) {
                response.sendRedirect("login.html");
                return;
            }

            // ✅ DB connection
            Connection con = DBConnection.getConnection();

            // ✅ Get ID from request
            int id = Integer.parseInt(request.getParameter("id"));

            // ✅ Delete query
            PreparedStatement ps = con.prepareStatement(
                "DELETE FROM members WHERE id=?"
            );

            ps.setInt(1, id);

            int i = ps.executeUpdate();

            PrintWriter out = response.getWriter();

            if (i > 0) {
                out.println("Member deleted successfully!");
            } else {
                out.println("Delete failed! Member not found.");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}