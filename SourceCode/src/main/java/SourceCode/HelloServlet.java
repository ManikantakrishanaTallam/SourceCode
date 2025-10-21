package SourceCode;



import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class HelloServlet   extends HttpServlet {
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello from Java Servlet!</h1>");
        out.println("<p>This is a simple web app deployed using Java and Tomcat<p>");
        out.println("</body></html>");
        out.println("<a href='hello'>Go to Hello Servlet</a>");
    }
	

}
