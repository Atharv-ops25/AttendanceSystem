package com.attendance.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class MarkAttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int employeeId = Integer.parseInt(request.getParameter("employee"));
        String status = request.getParameter("status");
        String date = request.getParameter("date");

        try {
            String url="jdbc:mysql://localhost:3306/employee_db";
            String uname="root";
            String pwd="root";
            Class.forName("com.mysql.cj.jdbc.Driver");

            System.out.println("Driver loaded");
            Connection con=DriverManager.getConnection(url,uname,pwd);
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO attendancee (employee_id, date, status) VALUES (?, ?, ?)");
            ps.setInt(1, employeeId);
            ps.setString(2, date);
            ps.setString(3, status);
            ps.executeUpdate();

            con.close();
            request.setAttribute("message", "Attendance marked successfully!");
            RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
            rd.forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
