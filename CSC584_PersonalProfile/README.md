# CSC584 Personal Profile Management System

## About This Project

This is my Personal Profile Management System for the CSC584 Individual Assignment 2. This application is an enhanced version of my previous Personal Profile Web Application from Assignment 1.

The system allows users to submit personal information, store profile records in a database, view saved profiles and search for profiles using Student ID or Name.

I kept the simple maroon and cream colour theme to make the application look neat and easy to read.

## Student Information

- **Name:** NUR SHAFIQAH NATASYA BINTI MOHD RAIS
- **Student ID:** 2025143103
- **Course:** Bachelor of Information Technology (Hons.)
- **Class:** CDCS2404A
- **Subject:** CSC584 Enterprise Programming

## Application Features

- **Add Profile:** Users can enter their personal information through a form.
- **View Profile:** Displays the submitted profile information after saving.
- **View All Profiles:** Displays all student profiles stored in the database.
- **Search Profile:** Allows users to search for profiles using Student ID or Name.

## Tools and Technologies

- HTML
- CSS
- Java Servlet
- JavaBean
- JDBC
- JSP
- Java DB (Derby)
- Apache NetBeans
- GlassFish Server 4.1.1

## Database Information

**Database Name:** StudentProfilesDB

**Table Name:** PROFILE

The table stores the following information:

- Student ID
- Name
- Programme
- Email
- Hobbies
- Introduction

The `database.sql` file contains the SQL statement to create the PROFILE table.

## Project Files

- `index.html` – Main page containing the profile form and search form.
- `ProfileServlet.java` – Processes submitted profile information and saves it into the database.
- `SearchProfileServlet.java` – Handles profile searches.
- `ProfileBean.java` – Stores the profile information using JavaBean.
- `DBConnection.java` – Establishes the database connection.
- `profile.jsp` – Displays the submitted profile.
- `viewProfiles.jsp` – Displays all saved profiles.
- `searchResults.jsp` – Displays the search results.
- `database.sql` – SQL script for creating the PROFILE table.
- `web.xml` – Configures the servlet mappings.
- `css/style.css` – Contains the application styling.

## How to Run the Project

1. Download and extract the project folder.
2. Open Apache NetBeans.
3. Select **File > Open Project**.
4. Choose the `CSC584_PersonalProfile` folder.
5. Make sure GlassFish Server is configured in NetBeans.
6. Create the `StudentProfilesDB` database and PROFILE table using the provided SQL script.
7. Right-click the project and select **Run**.
8. The application should open in your browser.
9. Submit a profile or use the search form to find an existing profile.

## Screenshots

### Personal Profile
![Personal Profile](screenshots/my%20personal%20profile.png)

### Personal Background
![Personal Background](screenshots/personal%20background.png)

### Profile
![Profile](screenshots/profile.png)

### Search Profile
![Search Profile](screenshots/search%20profile.png)

### Search Profile Result
![Search Profile Result](screenshots/search%20profile%20result.png)

### View All Profiles
![View All Profiles](screenshots/view%20all%20profile.png)

## Additional Information

This project follows the Model-View-Controller (MVC) concept. The ProfileBean acts as the Model, JSP pages act as the View, and Java Servlets act as the Controller.

The application uses JDBC to connect to the database and perform profile operations.
