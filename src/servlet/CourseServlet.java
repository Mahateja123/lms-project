package servlet;

import dao.DBConnection;
import model.Course;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/courses")
public class CourseServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("course_name");
        String desc = request.getParameter("description");
        String teacherIdStr = request.getParameter("teacher_id");
        int teacherId = 0;
        try { teacherId = Integer.parseInt(teacherIdStr); } catch (Exception ignored) {}

        try {
            Connection conn = DBConnection.getConnection();
            String sql = "INSERT INTO courses (course_name, description, teacher_id) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, name);
            ps.setString(2, desc);
            if (teacherId == 0) ps.setNull(3, java.sql.Types.INTEGER); else ps.setInt(3, teacherId);
            ps.executeUpdate();
            response.sendRedirect("viewCourses.jsp?msg=added");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("addCourse.jsp?error=1");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Course> list = new ArrayList<>();
        try {
            Connection conn = DBConnection.getConnection();
            String sql = "SELECT * FROM courses";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Course c = new Course();
                c.setCourseId(rs.getInt("course_id"));
                c.setCourseName(rs.getString("course_name"));
                c.setDescription(rs.getString("description"));
                c.setTeacherId(rs.getInt("teacher_id"));
                list.add(c);
            }
            request.setAttribute("courses", list);
            request.getRequestDispatcher("viewCourses.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("dashboard.jsp?error=1");
        }
    }
}

