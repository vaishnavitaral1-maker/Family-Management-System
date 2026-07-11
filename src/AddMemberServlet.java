import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;

public class AddMemberServlet extends HttpServlet {

    // When user clicks Add Member button/link
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        

        HttpSession session = request.getSession(false);

        // Check login session
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Open Add Member page
        RequestDispatcher rd = request.getRequestDispatcher("addmember.html");
       rd.forward(request, response);
    }

    // When form submits data
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Check login session
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");

        try {

            // Get form data
            String id= request.getParameter("id");
            String name = request.getParameter("name");
            String age = request.getParameter("age");
            String gender = request.getParameter("gender");
            String relation = request.getParameter("relation");
            String family_id = request.getParameter("family_id");

            // Database connection
            Connection con = DBConnection.getConnection();

            // Insert query
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO members(id, name, age,gender, relation,family_id) VALUES (?, ?, ?,?,?, ?)"
            );
            ps.setString(1, id);
            ps.setString(2, name);
            ps.setString(3, age);
            ps.setString(4, gender);
            ps.setString(5, relation);
            ps.setString(6, family_id);

            int i = ps.executeUpdate();

            if (i > 0) {
                response.sendRedirect("DashboardServlet");
            } else {
                response.getWriter().println("Member not added!");
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println(e.toString());
        }
    }
}