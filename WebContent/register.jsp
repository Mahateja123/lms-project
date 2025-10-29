<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
</head>
<body>
    <h2>Register</h2>

    <!-- Display success or error message -->
    <%
        String msg = request.getParameter("msg");
        String error = request.getParameter("error");
        if ("registered".equals(msg)) {
    %>
        <p style="color:green;">Registration successful! You can now log in.</p>
    <% } else if ("1".equals(error)) { %>
        <p style="color:red;">Registration failed. Try again.</p>
    <% } %>

    <form method="post" action="register">
        Name: <input type="text" name="name" required /><br/><br/>
        Email: <input type="email" name="email" required /><br/><br/>
        Password: <input type="password" name="password" required /><br/><br/>
        
        Role:
        <select name="role">
            <option value="student">Student</option>
            <option value="teacher">Teacher</option>
        </select><br/><br/>

        <button type="submit">Register</button>
    </form>

    <p><a href="login.jsp">Already have an account? Login</a></p>
</body>
</html>
