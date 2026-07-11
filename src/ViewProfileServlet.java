import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

import javax.servlet.annotation.WebServlet;

@WebServlet("/ViewProfileServlet")
public class ViewProfileServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

           HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.html");
            return;
            }
            

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int id = Integer.parseInt(request.getParameter("id"));

        try {
            Connection con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("SELECT * FROM members WHERE id=?");
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                out.println("<h2>Member Details</h2>");
                out.println("Name: " + rs.getString("name") + "<br>");
                out.println("Age: " + rs.getInt("age") + "<br>");
                out.println("Gender: " + rs.getString("gender") + "<br>");
                out.println("Family ID: " + rs.getInt("Family ID") + "<br>");
            }

        } catch (Exception e) {
            out.println("Error: " + e);
        }
    }
}