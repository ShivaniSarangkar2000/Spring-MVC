<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
    <meta charset="UTF-8">
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            padding: 50px;
            background-color: #f5f5f5;
        }

        .container {
            background-color: #fff;
            padding: 40px;
            border-radius: 10px;
            display: inline-block;
            box-shadow: 0 0 15px rgba(0, 0, 0, 0.15);
            max-width: 400px;
        }

        h1 {
            margin-bottom: 30px;
            color: #333;
        }

        .link-group {
            display: flex;
            flex-direction: column;
            align-items: center;
        }

        .link-group a {
            display: block;
            width: 100%;
            margin: 10px 0;
            padding: 12px 20px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 5px;
            transition: background-color 0.3s ease;
        }

        .link-group a:hover {
            background-color: #0056b3;
        }
    </style>
</head>

<body>
    <div class="container">
        <h1>Welcome</h1>
        <div class="link-group">
            <a href="/login">Login</a>
            <a href="/register">Register</a>
            <a href="/all-user">All Users</a>
        </div>
    </div>
</body>
</html>
