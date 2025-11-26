package com.mycompany.servlets;

import com.mongodb.client.*;
import org.bson.Document;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import javax.servlet.*;
import java.io.IOException;

@WebServlet("/ReportServlet")
public class ReportServlet extends HttpServlet {

    MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
    MongoDatabase db = mongoClient.getDatabase("cyberbullyingDB");
    MongoCollection<Document> reports = db.getCollection("reports");

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String user = req.getParameter("user");
        String text = req.getParameter("text");

        Document doc = new Document()
                .append("user", user)
                .append("text", text)
                .append("time", new java.util.Date());

        reports.insertOne(doc);

        req.setAttribute("msg", "Reported Successfully!");
        req.getRequestDispatcher("comment.jsp").forward(req, resp);
    }
}
