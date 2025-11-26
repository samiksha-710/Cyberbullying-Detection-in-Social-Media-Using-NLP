package com.mycompany.servlets;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    private final String ADMIN_USERNAME = "admin";
    private final String ADMIN_PASSWORD = "admin123"; // change yours

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("username");
        String pass = req.getParameter("password");

        if (user.equals(ADMIN_USERNAME) && pass.equals(ADMIN_PASSWORD)) {

            HttpSession session = req.getSession();
            session.setAttribute("admin", "true");

            resp.sendRedirect("admin_dashboard.jsp");
        } else {
            resp.getWriter().println("<h3 style='color:red;'>Invalid Admin Credentials</h3>");
        }
    }
}
