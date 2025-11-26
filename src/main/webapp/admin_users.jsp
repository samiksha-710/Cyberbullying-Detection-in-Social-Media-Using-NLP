<%@ page import="com.mongodb.client.*, org.bson.Document, java.util.*" %>
<%@ include file="admin_header.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>All Registered Users</title>

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: radial-gradient(circle at center, #0a0f2c, #000);
            color: white;
        }

        h1 {
            text-align: center;
            margin-top: 30px;
            color: #7e6bff;
            text-shadow: 0 0 15px rgba(126,107,255,0.6);
        }

        table {
            width: 85%;
            margin: 40px auto;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 0 18px rgba(126,107,255,0.4);
        }

        th {
            background: rgba(255,255,255,0.15);
            padding: 16px;
            color: #7e6bff;
            text-transform: uppercase;
            font-weight: bold;
            letter-spacing: 1px;
        }

        td {
            padding: 14px;
            border-bottom: 1px solid rgba(255,255,255,0.1);
            color: #ddd;
        }

        tr:hover {
            background: rgba(255,255,255,0.08);
            transition: 0.3s;
        }
    </style>

</head>
<body>

<h1>Registered Users</h1>

<table>
    <tr>
        <th>User ID</th>
        <th>Name</th>
        <th>Username</th>
        <th>Email</th>
    </tr>

<%
    try {
        // MongoDB Connection
        MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase db = mongoClient.getDatabase("cyberbullyingDB");
        MongoCollection<Document> users = db.getCollection("users");

        // Fetch all users
        FindIterable<Document> allUsers = users.find();

        int idCounter = 1;  // For display IDs (MongoDB _id is long)

        for (Document doc : allUsers) {

            String name = doc.getString("name");
            String email = doc.getString("email");
            String username = doc.getString("username");

%>

    <tr>
        <td><%= idCounter++ %></td>
        <td><%= name %></td>
        <td><%= username %></td>
        <td><%= email %></td>
    </tr>

<%
        }

        mongoClient.close();

    } catch (Exception e) {
        out.println("<tr><td colspan='4'>Error loading users: " + e + "</td></tr>");
    }
%>

</table>

</body>
</html>
