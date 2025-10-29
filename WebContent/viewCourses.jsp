<%@ page import="java.util.List" %>
<%@ page import="model.Course" %>
<%@ page session="true" %>
<%
    List<Course> courses = (List<Course>) request.getAttribute("courses");
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Courses</title></head>
<body>
<h2>Courses</h2>
<table border="1">
<tr><th>ID</th><th>Name</th><th>Description</th><th>Action</th></tr>
<% if (courses != null) {
    for (Course c : courses) { %>
        <tr>
            <td><%= c.getCourseId() %></td>
            <td><%= c.getCourseName() %></td>
            <td><%= c.getDescription() %></td>
            <td><a href="enroll?course_id=<%= c.getCourseId() %>">Enroll</a></td>
        </tr>
<%  }
} %>
</table>
</body>
</html>
