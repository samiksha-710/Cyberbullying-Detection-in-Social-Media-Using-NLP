<style>
    .nav {
        width: 100%;
        padding: 18px;
        display: flex;
        justify-content: center;
        gap: 40px;
        background: rgba(255,255,255,0.08);
        box-shadow: 0 0 10px rgba(126,107,255,0.4);
        border-bottom: 1px solid rgba(255,255,255,0.1);
    }

    .nav a {
        color: #7e6bff;
        text-decoration: none;
        font-weight: bold;
        font-size: 18px;
        transition: 0.3s;
        cursor: pointer;
    }

    .nav a:hover {
        color: white;
        text-shadow: 0 0 15px #7e6bff;
    }
</style>

<script>
    function confirmLogout() {
        if (confirm("Logout Admin?")) {
            window.location.href = "index.html";   // redirect to your system's home page
        }
    }
</script>

<div class="nav">
    <a href="admin_home.jsp">Dashboard</a>
    <a href="admin_users.jsp">Users</a>
    <a href="admin_reports.jsp">Reports</a>
    <a onclick="confirmLogout()">Logout</a>
</div>
