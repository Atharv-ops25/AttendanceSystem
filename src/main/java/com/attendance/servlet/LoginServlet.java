package com.attendance.servlet;

import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        boolean isValid = false;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/employee_db", "root", "root");

            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM employeess WHERE empname=? AND pwd=?");
            ps.setString(1, username);
            ps.setString(2,password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
            	  RequestDispatcher rd = request.getRequestDispatcher("mark.jsp");
                  request.setAttribute("empname",username);
                  rd.forward(request, response);
            }
            else {
                // ❌ Redirect back to login.jsp with error
                response.sendRedirect("login.jsp?error=true");
            }

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

      
    }
}