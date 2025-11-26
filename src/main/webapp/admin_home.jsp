<%@ page import="com.cyberbullying.util.MongoDBUtil" %>
<%@ page import="com.mongodb.client.MongoDatabase" %>
<%@ page import="com.mongodb.client.MongoCollection" %>
<%@ page import="org.bson.Document" %>
<%@ include file="admin_header.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard</title>

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: radial-gradient(circle at center, #0a0f2c, #000);
            color: white;
            text-align: center;
        }

        .stats-container {
            display: flex;
            justify-content: center;
            gap: 40px;
            margin-top: 50px;
        }

        .stat-box {
            width: 220px;
            background: rgba(255,255,255,0.1);
            padding: 25px;
            border-radius: 15px;
            box-shadow: 0 0 15px rgba(126,107,255,0.4);
        }

        .stat-box h2 {
            margin: 0;
            font-size: 40px;
            color: #7e6bff;
        }
    </style>
</head>
<body>

<%
    int userCount = 0;
    int commentsCount = 0;
    int reportsCount = 0;

    try {
        // Get MongoDB connection using util
        MongoDatabase database = MongoDBUtil.getDatabase();

        MongoCollection<Document> users = database.getCollection("users");
        MongoCollection<Document> comments = database.getCollection("comments");
        MongoCollection<Document> reports = database.getCollection("reports");

        userCount = (int) users.countDocuments();
        commentsCount = (int) comments.countDocuments();
        reportsCount = (int) reports.countDocuments();

    } catch (Exception e) {
        out.println("<p>Error: " + e + "</p>");
    }
%>

<h1>Admin Dashboard</h1>
<p>Welcome Administrator</p>

<div class="stats-container">
    <div class="stat-box">
        <h2><%= userCount %></h2>
        <p>Registered Users</p>
    </div>

    <div class="stat-box">
        <h2><%= commentsCount %></h2>
        <p>Total Analyzed Comments</p>
    </div>

    <div class="stat-box">
        <h2><%= reportsCount %></h2>
        <p>Reports Received</p>
    </div>
</div>

</body>
</html>
