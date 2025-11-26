<!DOCTYPE html>
<html>
<head>
    <title>Admin Login</title>
    <style>
        body {
            background: #1b1b3a;
            font-family: Arial;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            color: white;
        }

        .box {
            width: 350px;
            background: #2e2e52;
            padding: 25px;
            border-radius: 12px;
            box-shadow: 0px 0px 12px #6457d6;
        }

        input, button {
            width: 100%;
            padding: 10px;
            margin: 10px 0;
            border-radius: 8px;
            border: none;
        }

        button {
            background: #6457d6;
            color: white;
            cursor: pointer;
        }
    </style>
</head>
<body>

<div class="box">
    <h2>Admin Login</h2>

    <form action="AdminLoginServlet" method="post">
        <input type="text" name="username" placeholder="Admin Username" required>
        <input type="password" name="password" placeholder="Admin Password" required>
        
        <button type="submit">Login</button>
    </form>
</div>

</body>
</html>
