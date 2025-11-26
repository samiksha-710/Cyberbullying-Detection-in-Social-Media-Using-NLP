package com.mycompany.servlets;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import com.mongodb.client.*;
import org.bson.Document;

import static com.mongodb.client.model.Filters.eq;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // MongoDB connection (updated)
    MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
    MongoDatabase db = mongoClient.getDatabase("cyberbullyingDB");
    MongoCollection<Document> usersCollection = db.getCollection("users");

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // Check if user already exists
        Document existingUser = usersCollection.find(eq("email", email)).first();
        if(existingUser != null){
            response.getWriter().println("User already exists! Please login.");
            return;
        }

        // Insert new user
        Document user = new Document("name", name)
                            .append("email", email)
                            .append("password", password)
                            .append("isLoggedIn", true);

        usersCollection.insertOne(user);

        // Create session
        HttpSession session = request.getSession();
        session.setAttribute("user", name);

        response.sendRedirect("comment.jsp"); // redirect to main comment page
    }
}
