import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/triangle")
public class TriangleServlet extends HttpServlet {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        int a = Integer.parseInt(request.getParameter("a"));
        int b = Integer.parseInt(request.getParameter("b"));
        int c = Integer.parseInt(request.getParameter("c"));

        out.println("<html><body>");

        // Triangle Validation
        if (a + b > c && a + c > b && b + c > a) {

            out.println("<h2>Valid Triangle</h2>");

            // Triangle Type
            if (a == b && b == c) {
                out.println("<h3>Triangle Type: Equilateral</h3>");
            }
            else if (a == b || b == c || a == c) {
                out.println("<h3>Triangle Type: Isosceles</h3>");
            }
            else {
                out.println("<h3>Triangle Type: Scalene</h3>");
            }

            // Right Angle Check
            int x = a, y = b, z = c;

            // Sorting
            if (x > y) {
                int t = x;
                x = y;
                y = t;
            }

            if (y > z) {
                int t = y;
                y = z;
                z = t;
            }

            if (x > y) {
                int t = x;
                x = y;
                y = t;
            }

            // Pythagoras Theorem
            if (x*x + y*y == z*z) {
                out.println("<h3>It is Right-Angled Triangle</h3>");
            }
            else {
                out.println("<h3>It is NOT Right-Angled Triangle</h3>");
            }

        } else {
            out.println("<h2>Invalid Triangle</h2>");
        }

        out.println("</body></html>");
    }
}