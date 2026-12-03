<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%!
    // Escape special characters before displaying submitted information
    public String escapeHtml(Object value) {
        if (value == null) {
            return "";
        }

        String text = value.toString();
        text = text.replace("&", "&amp;");
        text = text.replace("<", "&lt;");
        text = text.replace(">", "&gt;");
        text = text.replace("\"", "&quot;");
        text = text.replace("'", "&#39;");

        return text;
    }
%>
<%
    // Check whether the profile information was submitted
    if (request.getAttribute("profileName") == null) {
        response.sendRedirect("index.html");
        return;
    }

    String name = escapeHtml(request.getAttribute("profileName"));
    String studentId = escapeHtml(request.getAttribute("studentId"));
    String programme = escapeHtml(request.getAttribute("programme"));
    String email = escapeHtml(request.getAttribute("email"));
    String hobbies = escapeHtml(request.getAttribute("hobbies"));
    String introduction = escapeHtml(request.getAttribute("introduction"));
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>My Personal Profile | CSC584</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <main class="container profile-container">
        <h1>My Personal Profile</h1>

        <h2>Personal Information</h2>

        <div class="profile-item">
            <strong>Full Name:</strong> <%= name %>
        </div>
        <div class="profile-item">
            <strong>Student ID:</strong> <%= studentId %>
        </div>
        <div class="profile-item">
            <strong>Programme:</strong> <%= programme %>
        </div>
        <div class="profile-item">
            <strong>Email Address:</strong> <%= email %>
        </div>
        <div class="profile-item">
            <strong>Hobbies:</strong> <%= hobbies %>
        </div>

        <h2>About Me</h2>
        <p class="about-text"><%= introduction %></p>

        <a href="index.html" class="back-link">Back to Profile Form</a>
    </main>
</body>
</html>
