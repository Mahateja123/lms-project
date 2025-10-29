package servlet;

import dao.DBConnection;
import model.User;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/submitQuiz")
public class QuizServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String quizIdStr = request.getParameter("quiz_id");
        int quizId = Integer.parseInt(quizIdStr);
        int score = 0;

        try {
            Connection conn = DBConnection.getConnection();
            String qSql = "SELECT question_id, correct_option FROM questions WHERE quiz_id = ?";
            PreparedStatement qps = conn.prepareStatement(qSql);
            qps.setInt(1, quizId);
            ResultSet qrs = qps.executeQuery();
            while (qrs.next()) {
                int qid = qrs.getInt("question_id");
                String correct = qrs.getString("correct_option");
                String answer = request.getParameter("q_" + qid);
                if (answer != null && answer.equalsIgnoreCase(correct)) score++;
            }

            HttpSession session = request.getSession(false);
            if (session == null) { response.sendRedirect("login.jsp"); return; }
            Object userObj = session.getAttribute("user");
            if (userObj == null) { response.sendRedirect("login.jsp"); return; }
            int studentId = ((User)userObj).getId();

            String insert = "INSERT INTO quiz_results (quiz_id, student_id, score) VALUES (?, ?, ?)";
            PreparedStatement ips = conn.prepareStatement(insert);
            ips.setInt(1, quizId);
            ips.setInt(2, studentId);
            ips.setInt(3, score);
            ips.executeUpdate();

            response.sendRedirect("dashboard.jsp?quizscore=" + score);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?error=1");
        }
    }
}
