<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page session="true" %>
<%
    String username = (String) session.getAttribute("user");
    if (username == null) {
        response.sendRedirect("login.html");
        return;
    }

    Integer positive = (Integer) request.getAttribute("positive");
    Integer neutral  = (Integer) request.getAttribute("neutral");
    Integer negative = (Integer) request.getAttribute("negative");
    String commentsExtracted = (String) request.getAttribute("comments_analyzed");
    String error = (String) request.getAttribute("error");

    if (positive == null) positive = 0;
    if (neutral == null)  neutral = 0;
    if (negative == null) negative = 0;
%>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Cyberbullying Detection</title>
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.5.0/css/all.min.css">
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>

    <style>
        body { height: 100vh; margin: 0; font-family: 'Poppins', sans-serif;
            background: radial-gradient(circle at center, #0a0f2c, #000);
            color: #fff; display: flex; flex-direction: column; align-items: center; }
        h1 { margin-top: 20px; color: #7e6bff; text-shadow: 0 0 15px #7e6bff; }
        .form-container { background: rgba(255,255,255,0.08); padding: 25px;
            border-radius: 15px; width: 60%; margin-top: 30px;
            box-shadow: 0 0 15px rgba(126,107,255,0.6); }
        input[type="file"] { width: 100%; padding: 12px; margin: 15px 0;
            border-radius: 10px; border: none; background: rgba(255,255,255,0.09); color: #ddd; }
        button { background: #6457d6; color: white; padding: 12px 25px; border: none;
            border-radius: 10px; width: 100%; cursor: pointer; font-size: 16px; transition: 0.3s; }
        button:hover { background: #7e6bff; box-shadow: 0 0 15px #7e6bff; }
        #chartContainer { width: 250px; height: 250px; }
        .chart-section { margin-top: 25px; display: flex; gap: 40px; }
        #percentages { background: rgba(255,255,255,0.07); padding: 15px; border-radius: 10px; width: 170px; }
        #userAnalysis { width: 60%; margin-top: 30px; background: rgba(255,255,255,0.08);
            padding: 20px; border-radius: 10px; box-shadow: 0 0 12px rgba(126,107,255,0.4); }
        #reportBtn { background: #e63946; margin-top: 15px; font-weight: bold; }
        #reportBtn:hover { background: #ff4d5b; box-shadow: 0 0 10px #ff4d5b; }
    </style>
</head>

<body>

<h1>Cyberbullying Detection Dashboard</h1>
<p>Welcome, <strong><%= username %></strong> 👋</p>

<div class="form-container">

    <form action="<%= request.getContextPath() %>/ImageCommentServlet" method="post" enctype="multipart/form-data">
        <label><strong>Upload Comment Screenshot:</strong></label>
        <input type="file" name="image" accept="image/*" required>
        <button type="submit">🔍 Analyze Comments</button>
    </form>

    <% if (error != null) { %>
        <p style="color:red; margin-top:15px;">⚠️ <%= error %></p>
    <% } %>

</div>

<% if (commentsExtracted != null) { %>

<div class="chart-section">
    <div id="chartContainer"><canvas id="chart"></canvas></div>

    <div id="percentages">
        <p>Positive: <%= positive %></p>
        <p>Neutral: <%= neutral %></p>
        <p>Negative: <%= negative %></p>
    </div>
</div>

<div id="userAnalysis">
    <h3>👤 Extracted Text</h3>
    <p><%= commentsExtracted %></p>

    <!-- ⭐ WORKING REPORT BUTTON (FORM ADDED) -->
    <form action="ReportServlet" method="post">
        <input type="hidden" name="user" value="<%= username %>">
        <input type="hidden" name="text" value="<%= commentsExtracted %>">
        <button type="submit" id="reportBtn">🚨 Report to Administrator</button>
    </form>

</div>

<% } %>

<script>
const pos = <%= positive %>;
const neu = <%= neutral %>;
const neg = <%= negative %>;

const ctx = document.getElementById("chart").getContext("2d");
new Chart(ctx, {
    type: "doughnut",
    data: {
        labels: ["Positive", "Neutral", "Negative"],
        datasets: [{
            data: [pos, neu, neg],
            backgroundColor: ["#4caf50", "#ffc107", "#f44336"]
        }]
    },
    options: { plugins: { legend: { position: "bottom" } } }
});
</script>

</body>
</html>
