import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;

public class LoggingFilter implements Filter {

    public void init(FilterConfig filterConfig) {
    }

    public void doFilter(ServletRequest request,
                         ServletResponse response,
                         FilterChain chain)
            throws IOException, ServletException {

        HttpServletRequest req = (HttpServletRequest) request;

        String url = req.getRequestURI();

        AppLogger.log("Request received: " + url);
        AppLogger.log("Method: " + req.getMethod());

        AppLogger.log("IP Address: " + req.getRemoteAddr());

        try {

            chain.doFilter(request, response);

        } catch (Exception e) {

            AppLogger.error(e);
            throw e;

        }
    }

    public void destroy() {
    }
}