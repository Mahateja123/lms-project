<%@ page import="java.sql.*,dao.DBConnection" %>
<%
    String quizId = request.getParameter("quiz_id");
    if (quizId == null) { out.println("No quiz selected"); return; }
    Connection conn = DBConnection.getConnection();
    PreparedStatement ps = conn.prepareStatement("SELECT * FROM questions WHERE quiz_id = ?");
    ps.setInt(1, Integer.parseInt(quizId));
    ResultSet rs = ps.executeQuery();
%>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Quiz</title></head>
<body>
<form method="post" action="submitQuiz">
<input type="hidden" name="quiz_id" value="<%= quizId %>" />
<%
    while (rs.next()) {
        int qid = rs.getInt("question_id");
        out.println("<p>" + rs.getString("question_text") + "</p>");
        out.println("A <input type='radio' name='q_"+qid+"' value='A' /> " + rs.getString("option_a") + "<br/>");
        out.println("B <input type='radio' name='q_"+qid+"' value='B' /> " + rs.getString("option_b") + "<br/>");
        out.println("C <input type='radio' name='q_"+qid+"' value='C' /> " + rs.getString("option_c") + "<br/>");
        out.println("D <input type='radio' name='q_"+qid+"' value='D' /> " + rs.getString("option_d") + "<br/>");
    }
%>
<button type="submit">Submit Quiz</button>
</form>
</body>
</html>
