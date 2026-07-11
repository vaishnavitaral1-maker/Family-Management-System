import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class CountServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

           HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.html");
            return;
            }
            
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/family_db",
                "root",
                "brave@girl@1234"
            );

            // Total
            PreparedStatement ps1 = con.prepareStatement("SELECT COUNT(*) FROM members");
            ResultSet rs1 = ps1.executeQuery();
            rs1.next();
            int total = rs1.getInt(1);

            // Male
            PreparedStatement ps2 = con.prepareStatement("SELECT COUNT(*) FROM members WHERE gender='Male'");
            ResultSet rs2 = ps2.executeQuery();
            rs2.next();
            int male = rs2.getInt(1);

            // Female
            PreparedStatement ps3 = con.prepareStatement("SELECT COUNT(*) FROM members WHERE gender='Female'");
            ResultSet rs3 = ps3.executeQuery();
            rs3.next();
            int female = rs3.getInt(1);

            // Children (<18)
            PreparedStatement ps4 = con.prepareStatement("SELECT COUNT(*) FROM members WHERE age < 18");
            ResultSet rs4 = ps4.executeQuery();
            rs4.next();
            int child = rs4.getInt(1);

            // UI
            out.println("<h2>Dashboard</h2>");
            out.println("<style>");
out.println("body { font-family: Arial; text-align:center; background:#f2f2f2; }");

out.println(".card { display:inline-block; background:white; padding:20px; margin:15px; width:200px; border-radius:10px; box-shadow:0 0 10px gray; }");

out.println(".title { font-size:18px; }");
out.println(".count { font-size:30px; font-weight:bold; color:blue; }");

out.println("</style>");

out.println("<h1>Dashboard</h1>");

// Cards
out.println("<div class='card'>");
out.println("<a href='ViewMembersServlet' style='text-decoration:none; color:black;'>");
out.println("<div class='title'>Total Members</div>");
out.println("<div class='count'>" + total + "</div>");
out.println("</a>");
out.println("</div>");

out.println("<div class='card'>");
out.println("<a href='ViewMembersServlet?gender=Male' style='text-decoration:none; color:black;'>");
out.println("<div class='title'>Male</div>");
out.println("<div class='count'>" + male + "</div>");
out.println("</a>");
out.println("</div>");

out.println("<div class='card'>");
out.println("<a href='ViewMembersServlet?gender=Female' style='text-decoration:none; color:black;'>");
out.println("<div class='title'>Female</div>");
out.println("<div class='count'>" + female + "</div>");
out.println("</a>");
out.println("</div>");

out.println("<div class='card'>");
out.println("<a href='ViewMembersServlet?age=child' style='text-decoration:none; color:black;'>");
out.println("<div class='title'>Children</div>");
out.println("<div class='count'>" + child + "</div>");
out.println("</a>");
out.println("</div>");

           out.println("<a class='back-btn' href='DashboardServlet'>Back to Dashboard</a>");

            con.close();

        } catch (Exception e) {
            out.println(e);
        }
    }
}
