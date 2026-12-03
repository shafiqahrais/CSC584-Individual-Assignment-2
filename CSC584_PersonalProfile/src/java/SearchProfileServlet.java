import bean.ProfileBean;
import util.DBConnection;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class SearchProfileServlet extends HttpServlet {

    protected void processRequest(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String keyword = request.getParameter("keyword");

        List<ProfileBean> profiles = new ArrayList<ProfileBean>();

        Connection conn = DBConnection.createConnection();

        try {
            String sql = "SELECT * FROM PROFILE "
                    + "WHERE STUDENTID LIKE ? OR NAME LIKE ?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                ProfileBean profile = new ProfileBean();

                profile.setStudentID(rs.getString("STUDENTID"));
                profile.setName(rs.getString("NAME"));
                profile.setProgramme(rs.getString("PROGRAMME"));
                profile.setEmail(rs.getString("EMAIL"));
                profile.setHobbies(rs.getString("HOBBIES"));
                profile.setIntroduction(rs.getString("INTRODUCTION"));

                profiles.add(profile);
            }

            rs.close();
            ps.close();

            request.setAttribute("profiles", profiles);
            request.setAttribute("keyword", keyword);

            RequestDispatcher dispatcher =
                    request.getRequestDispatcher("/searchResults.jsp");

            dispatcher.forward(request, response);

        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Error searching profile: "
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

        processRequest(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        processRequest(request, response);
    }
}