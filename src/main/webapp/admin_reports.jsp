<%@ page import="com.mongodb.client.*, org.bson.Document, java.util.*" %>
<%@ include file="admin_header.jsp" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Reports</title>

    <style>
        body {
            font-family: 'Poppins', sans-serif;
            background: radial-gradient(circle at center, #0a0f2c, #000);
            color: white;
        }

        h1 {
            text-align: center;
            margin-top: 30px;
            color: #ff4d5b;
            text-shadow: 0 0 15px rgba(255,77,91,0.6);
        }

        table {
            width: 85%;
            margin: 40px auto;
            border-collapse: collapse;
            background: rgba(255,255,255,0.05);
            border-radius: 12px;
            overflow: hidden;
            box-shadow: 0 0 18px rgba(255,77,91,0.4);
        }

        th {
            background: rgba(255,255,255,0.15);
            padding: 16px;
            color: #ff4d5b;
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

<h1>User Reports</h1>

<table>
    <tr>
        <th>Report ID</th>
        <th>User</th>
        <th>Reported Text</th>
        <th>Date</th>
    </tr>

<%
    try {
        MongoClient mongo = MongoClients.create("mongodb://localhost:27017");
        MongoDatabase db = mongo.getDatabase("cyberbullyingDB");
        MongoCollection<Document> reports = db.getCollection("reports");

        FindIterable<Document> allReports = reports.find();

        int reportId = 1;

        for (Document d : allReports) {

            String user = d.getString("user");
            String text = d.getString("text");

            Date dateValue = d.getDate("time");
            String date = (dateValue != null) ? dateValue.toString() : "N/A";
%>

    <tr>
        <td><%= reportId++ %></td>
        <td><%= user %></td>
        <td><%= text %></td>
        <td><%= date %></td>
    </tr>

<%
        }

        mongo.close();

    } catch (Exception e) {
        out.println("<tr><td colspan='4'>Error: " + e + "</td></tr>");
    }
%>

</table>

</body>
</html>
