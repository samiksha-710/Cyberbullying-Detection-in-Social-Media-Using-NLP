package com.mycompany.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // MongoDB connection (updated for driver 4.x)
    MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
    MongoDatabase db = mongoClient.getDatabase("cyberbullyingDB");
    MongoCollection<Document> usersCollection = db.getCollection("users");

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Document user = usersCollection.find(eq("email", email)).first();

        if(user != null && user.getString("password").equals(password)) {
            // User exists → create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user.getString("name")); // store name in session
            response.sendRedirect("comment.jsp"); // redirect to main comment page
        } else {
            // New user → redirect to registration page
            response.sendRedirect("register.html");
        }
    }
}
