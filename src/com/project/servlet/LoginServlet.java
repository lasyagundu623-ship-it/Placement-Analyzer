package com.project.servlet;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

import com.project.DBConnection;

public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");
        String id = request.getParameter("id");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE name=? AND id=?");
            ps.setString(1, name);
            ps.setInt(2, Integer.parseInt(id));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Login successful → forward to search page
                RequestDispatcher rd = request.getRequestDispatcher("search.jsp");
                rd.forward(request, response);
            } else {
                // Login failed → back to index.jsp with error
                request.setAttribute("error", "Invalid name or ID");
                RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
            rd.forward(request, response);
        }
    }
}