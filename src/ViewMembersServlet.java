
import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ViewMembersServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

           HttpSession session = request.getSession(false);

        if(session == null || session.getAttribute("user") == null){
            response.sendRedirect("login.html");
            return;
            }
            
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("Family ID = " + request.getParameter("familyId") + "<br>");
out.println("<form method='get' action='ViewMembersServlet'>");

// Search
out.println("<input type='text' name='search' placeholder='Search by name'>");

// Gender
out.println("<select name='gender'>");
out.println("<option value=''>All Gender</option>");
out.println("<option value='Male'>Male</option>");
out.println("<option value='Female'>Female</option>");
out.println("</select>");

// Age
out.println("<select name='age'>");
out.println("<option value=''>All Age</option>");
out.println("<option value='child'>Child (<18)</option>");
out.println("<option value='adult'>Adult (18+)</option>");
out.println("</select>");

// Family ID
out.println("<input type='number' name='familyId' placeholder='Family ID'>");

// Submit
out.println("<input type='submit' value='Filter'>");

out.println("</form><br>");

out.println("<style>");
out.println("table {border-collapse: collapse; width: 80%; margin:auto;}");
out.println("th, td {border:1px solid black; padding:10px; text-align:center;}");
out.println("th {background-color:lightblue;}");
out.println("input, select {padding:5px; margin:5px;}");
out.println("</style>");




        out.println("<a style='padding:8px 15px; background:blue; color:white; text-decoration:none; border-radius:5px;' href='DashboardServlet'>Back to Dashboard</a><br><br>");
        
        out.println("<table border='1'>");
        out.println("<tr><th>Name</th><th>Age</th><th>Gender</th><th>Relation</th><th>Family ID</th><th>View</th><th>Delete</th><th>Edit</th></tr>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/family_db",
                "root",
                "brave@girl@1234"
            );

            String search = request.getParameter("search");
            String familyId = request.getParameter("familyId");
            String gender = request.getParameter("gender");
            String age = request.getParameter("age");

            String query = "SELECT * FROM members WHERE 1=1";


            if (search != null && !search.isEmpty()) {
                 query += " AND name LIKE ?";
             }
            if (gender != null && !gender.isEmpty()) {
                  query += " AND gender = ?";
              }

if (familyId != null && !familyId.isEmpty()) {
    query += " AND family_id = ?";
}

if (age != null && !age.isEmpty()) {
    if (age.equals("child")) {
        query += " AND age < 18";
    } else if (age.equals("adult")) {
        query += " AND age >= 18";
    }
}

PreparedStatement ps = con.prepareStatement(query);

int i = 1;


if (search != null && !search.isEmpty()) {
    ps.setString(i++, "%" + search + "%");
}

if (gender != null && !gender.isEmpty()) {
    ps.setString(i++, gender);
}


if (familyId != null && !familyId.isEmpty()) {
    ps.setInt(i++, Integer.parseInt(familyId));
}


ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                out.println("<tr>");
                out.println("<td>" + rs.getString("name") + "</td>");
                out.println("<td>" + rs.getInt("age") + "</td>");
                out.println("<td>" + rs.getString("gender") + "</td>");
                out.println("<td>" + rs.getString("relation") + "</td>");
                out.println("<td>" + rs.getInt("family_id") + "</td>");

                out.println("<td>");
out.println("<a href='ViewProfileServlet?id=" + rs.getInt("id") + "'>View</a>");
out.println("</td>");

// ✅ Delete
out.println("<td>");
out.println("<a style='color:red;' href='DeleteMemberServlet?id=" + rs.getInt("id") + "'>Delete</a>");
out.println("</td>");

// ✅ Edit
out.println("<td>");
out.println("<a style='color:green;' href='EditMemberServlet?id=" + rs.getInt("id") + "'>Edit</a>");
out.println("</td>");
out.println("</tr>");
            }

            out.println("</table>");
                   con.close();

        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
