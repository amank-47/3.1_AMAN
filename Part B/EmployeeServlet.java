import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class EmployeeServlet extends HttpServlet {
    // Update these with your database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/yourdbname";
    private static final String USER = "root";
    private static final String PASS = "yourpassword";

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empIdParam = request.getParameter("empid");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            Statement stmt = conn.createStatement();
            ResultSet rs;

            out.println("<html><body>");
            out.println("<h2>Employee Records</h2>");
            out.println("<form action='EmployeeServlet' method='GET'>"
                        + "Search Employee by ID: <input type='text' name='empid'>"
                        + "<input type='submit' value='Search'>"
                        + "</form><br>");

            if (empIdParam != null && !empIdParam.isEmpty()) {
                // Search by EmpID
                rs = stmt.executeQuery("SELECT * FROM Employee WHERE EmpID=" + empIdParam);
            } else {
                // Show all records
                rs = stmt.executeQuery("SELECT * FROM Employee");
            }

            out.println("<table border='1'><tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr>"
                        + "<td>" + rs.getInt("EmpID") + "</td>"
                        + "<td>" + rs.getString("Name") + "</td>"
                        + "<td>" + rs.getDouble("Salary") + "</td>"
                        + "</tr>");
            }
            out.println("</table>");
            if (!found && empIdParam != null && !empIdParam.isEmpty()) {
                out.println("<p>No employee found with ID " + empIdParam + ".</p>");
            }
            out.println("</body></html>");

            rs.close();
            stmt.close();
            conn.close();
        } catch (Exception e) {
            out.println("Error: " + e.getMessage());
        }
        out.close();
    }
}
