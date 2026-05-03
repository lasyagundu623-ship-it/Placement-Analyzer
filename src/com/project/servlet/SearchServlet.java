package com.project.servlet;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;
import com.project.DBConnection;

public class SearchServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name = request.getParameter("name");

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement("SELECT * FROM students WHERE name=?");
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                float cgpa = rs.getFloat("cgpa");
                int internships = rs.getInt("internships");
                String skills = rs.getString("skills");

                float predictedLPA = 0;
                String skillSet = skills.toLowerCase();

                // Core prediction logic
                if (cgpa >= 9 && internships >= 2 && skillSet.contains("dsa")) predictedLPA = 12;
                else if (cgpa >= 8) predictedLPA = 8;
                else if (cgpa >= 7) predictedLPA = 5;
                else predictedLPA = 3;

                // Bonus points
                if (skillSet.contains("dsa")) predictedLPA += 2;
                if (skillSet.contains("web")) predictedLPA += 1;
                if (internships >= 3) predictedLPA += 2;

                if (predictedLPA > 15) predictedLPA = 15;

                // Prediction label
                String prediction = (predictedLPA >= 10) ? "High Chance" :
                                    (predictedLPA >= 6) ? "Moderate Chance" : "Low Chance";

                // Suggestion
                String suggestion = (cgpa < 7) ? "Improve CGPA" :
                                    (!skillSet.contains("dsa")) ? "Learn DSA" :
                                    (internships < 2) ? "Do more internships" : "Placement Ready";

                // Set attributes for result.jsp
                request.setAttribute("name", name);
                request.setAttribute("cgpa", cgpa);
                request.setAttribute("skills", skills);
                request.setAttribute("internships", internships);
                request.setAttribute("salary", predictedLPA);
                request.setAttribute("prediction", prediction);
                request.setAttribute("suggestion", suggestion);

                RequestDispatcher rd = request.getRequestDispatcher("result.jsp");
                rd.forward(request, response);

            } else {
                request.setAttribute("error", "Student not found");
                RequestDispatcher rd = request.getRequestDispatcher("search.jsp");
                rd.forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Database error: " + e.getMessage());
            RequestDispatcher rd = request.getRequestDispatcher("search.jsp");
            rd.forward(request, response);
        }
    }
}