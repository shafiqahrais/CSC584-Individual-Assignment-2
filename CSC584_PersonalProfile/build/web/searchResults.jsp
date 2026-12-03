<%@page import="java.util.List"%>
<%@page import="bean.ProfileBean"%>

<!DOCTYPE html>
<html>
<head>
    <title>Search Results</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>

    <h1>Search Profile Results</h1>

    <p>Search Keyword: <%= request.getAttribute("keyword") %></p>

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
            List<ProfileBean> profiles =
                    (List<ProfileBean>) request.getAttribute("profiles");

            if (profiles != null && !profiles.isEmpty()) {
                for (ProfileBean profile : profiles) {
        %>

        <tr>
            <td><%= profile.getStudentID() %></td>
            <td><%= profile.getName() %></td>
            <td><%= profile.getProgramme() %></td>
            <td><%= profile.getEmail() %></td>
            <td><%= profile.getHobbies() %></td>
            <td><%= profile.getIntroduction() %></td>
        </tr>

        <%
                }
            } else {
        %>

        <tr>
            <td colspan="6">No profile found.</td>
        </tr>

        <%
            }
        %>

    </table>

    <br>
    <a href="index.html">Back to Home</a>

</body>
</html>