import bean.ProfileBean;
import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class ProfileServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // Get the information submitted from the HTML form
        String name = request.getParameter("name");
        String studentId = request.getParameter("studentId");
        String programme = request.getParameter("programme");
        String email = request.getParameter("email");
        String hobbies = request.getParameter("hobbies");
        String introduction = request.getParameter("introduction");

        // Create ProfileBean object
        ProfileBean profile = new ProfileBean();

        profile.setStudentID(studentId);
        profile.setName(name);
        profile.setProgramme(programme);
        profile.setEmail(email);
        profile.setHobbies(hobbies);
        profile.setIntroduction(introduction);

        // Insert profile information into database
        Connection conn = DBConnection.createConnection();

        try {
            String sql = "INSERT INTO PROFILE "
                    + "(STUDENTID, NAME, PROGRAMME, EMAIL, HOBBIES, INTRODUCTION) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, profile.getStudentID());
            ps.setString(2, profile.getName());
            ps.setString(3, profile.getProgramme());
            ps.setString(4, profile.getEmail());
            ps.setString(5, profile.getHobbies());
            ps.setString(6, profile.getIntroduction());

            ps.executeUpdate();

            ps.close();

            // Pass saved profile information to JSP page
            request.setAttribute("profileName", profile.getName());
            request.setAttribute("studentId", profile.getStudentID());
            request.setAttribute("programme", profile.getProgramme());
            request.setAttribute("email", profile.getEmail());
            request.setAttribute("hobbies", profile.getHobbies());
            request.setAttribute("introduction", profile.getIntroduction());

            // Forward the request to profile.jsp
            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/profile.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error saving profile: "
                    + e.getMessage());

        } finally {
            try {
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.sendRedirect("index.html");
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }
}