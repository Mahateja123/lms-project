<%@ page session="true" %>
<%@ page import="model.User" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Add Course</title></head>
<body>
<h2>Add Course</h2>
<form method="post" action="courses">
    Course Name: <input type="text" name="course_name" required /><br/>
    Description: <textarea name="description"></textarea><br/>
    Teacher ID: <input type="text" name="teacher_id" value="<%= user.getId() %>" /><br/>
    <button type="submit">Add</button>
</form>
</body>
</html>
