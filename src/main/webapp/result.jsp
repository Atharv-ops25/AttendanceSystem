<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Message Page</title>
    <style>
        body {
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #f8f9fa, #e0e0e0);
            text-align: center;
            padding-top: 100px;
        }
        h2 {
            color: #4CAF50;
            font-size: 24px;
            margin-bottom: 30px;
        }
        a {
            text-decoration: none;
            background-color: #4CAF50;
            color: white;
            padding: 10px 20px;
            border-radius: 5px;
            font-weight: bold;
            transition: background-color 0.3s ease;
        }
        a:hover {
            background-color: #45a049;
        }
    </style>
</head>
<body>
    <h2><%= request.getAttribute("message") %></h2>
    <a href="login.jsp">Back to Home</a>
</body>
</html>