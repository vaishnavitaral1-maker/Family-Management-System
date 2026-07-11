import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class ErrorServlet extends HttpServlet {

    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        Integer status = (Integer) req.getAttribute("javax.servlet.error.status_code");
        String uri = (String) req.getAttribute("javax.servlet.error.request_uri");

        AppLogger.logRequest(uri, status);

        res.getWriter().println("Error: " + status);
    }
}