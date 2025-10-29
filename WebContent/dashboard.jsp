<%@ page import="model.User" %>
<%@ page session="true" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Dashboard</title></head>
<body>
<h2>Welcome, <%= user.getName() %> (<%= user.getRole() %>)</h2>
<ul>
  <li><a href="courses">View Courses</a></li>
  <li><a href="addCourse.jsp">Add Course</a></li>
  <li><a href="logout.jsp">Logout</a></li>
</ul>
<% if (request.getParameter("quizscore") != null) { %>
    <p>Your quiz score: <%= request.getParameter("quizscore") %></p>
<% } %>
</body>
</html>
