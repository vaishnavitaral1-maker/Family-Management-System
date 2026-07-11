import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EditMemberServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

           HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.html");
            return;
            }
            
        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/family_db",
                "root",
                "brave@girl@1234"
            );

            PreparedStatement ps = con.prepareStatement("SELECT * FROM members WHERE id=?");
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                response.setContentType("text/html");
                PrintWriter out = response.getWriter();

                out.println("<form action='UpdateMemberServlet' method='post'>");
                out.println("<input type='hidden' name='id' value='" + id + "'/>");
                out.println("Name: <input type='text' name='name' value='" + rs.getString("name") + "'/><br>");
                out.println("Age: <input type='text' name='age' value='" + rs.getInt("age") + "'/><br>");
                out.println("<input type='submit' value='Update'/>");
                out.println("</form>");
            }

            con.close();
        } catch (Exception e) {
            response.getWriter().println(e);
        }
    }
}
