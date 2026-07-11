import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class DashboardServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect("login.html");
            return;
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Dashboard</title>");

        // CSS Styling
        out.println("<style>");
        out.println("body{font-family:Arial;background:linear-gradient(to right,#56ccf2,#2f80ed);text-align:center;color:white;}");
        out.println(".container{margin-top:50px;}");
        out.println(".title{font-size:32px;margin-bottom:20px;}");
        out.println(".card{display:inline-block;background:white;color:#333;padding:20px;margin:15px;width:200px;border-radius:12px;box-shadow:0 0 15px rgba(0,0,0,0.2);transition:0.3s;}");
        out.println(".card:hover{transform:scale(1.05);}");
        out.println(".btn{display:block;margin-top:10px;padding:8px;background:#2f80ed;color:white;text-decoration:none;border-radius:6px;}");
        out.println(".btn:hover{background:#1c5fb8;}");
        out.println(".logout{margin-top:30px;display:inline-block;background:red;padding:10px 20px;color:white;border-radius:8px;text-decoration:none;}");
        out.println("</style>");

        out.println("</head><body>");

        out.println("<div class='container'>");
        out.println("<div class='title'>Family Management System</div>");

        // Cards
        out.println("<div class='card'>");
        out.println("<h3>Add Member</h3>");
        out.println("<a class='btn' href='AddMemberServlet'>Open</a>");
        out.println("</div>");

        out.println("<div class='card'>");
        out.println("<h3>View Members</h3>");
        out.println("<a class='btn' href='ViewMembersServlet'>Open</a>");
        out.println("</div>");

        out.println("<div class='card'>");
        out.println("<h3>Statistics</h3>");
        out.println("<a class='btn' href='CountServlet'>View</a>");
        out.println("</div>");

        // Logout
        out.println("<div>");
        out.println("<a class='logout' href='LogoutServlet'>Logout</a>");
        out.println("</div>");

        out.println("</div>");
        out.println("</body></html>");
    }
}