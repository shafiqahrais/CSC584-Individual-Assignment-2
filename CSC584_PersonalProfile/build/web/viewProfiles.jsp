<%@page import="java.sql.ResultSet"%>
<%@page import="java.sql.Statement"%>
<%@page import="java.sql.Connection"%>
<%@page import="util.DBConnection"%>

<!DOCTYPE html>
<html>
<head>
    <title>View Profiles</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <h1>Student Profiles</h1>

    <table border="1">
        <tr>
            <th>Student ID</th>
            <th>Name</th>
            <th>Programme</th>
            <th>Email</th>
            <th>Hobbies</th>
            <th>Introduction</th>
        </tr>

        <%
            Connection conn = null;
            Statement stmt = null;
            ResultSet rs = null;

            try {
                conn = DBConnection.createConnection();
                stmt = conn.createStatement();

                rs = stmt.executeQuery("SELECT * FROM PROFILE");

                while (rs.next()) {
        %>

        <tr>
            <td><%= rs.getString("STUDENTID") %></td>
            <td><%= rs.getString("NAME") %></td>
            <td><%= rs.getString("PROGRAMME") %></td>
            <td><%= rs.getString("EMAIL") %></td>
            <td><%= rs.getString("HOBBIES") %></td>
            <td><%= rs.getString("INTRODUCTION") %></td>
        </tr>

        <%
                }
            } catch (Exception e) {
                out.println("Error: " + e.getMessage());
            } finally {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            }
        %>

    </table>

    <br>
    <a href="index.html">Back to Home</a>

</body>
</html>