<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
</head>
<body>
    <h2>${msg}</h2>

    <form action="/register" method="post">
        <label>Username:</label>
        <input type="text" name="username" required><br><br>

        <label>Password:</label>
        <input type="password" name="password" required><br><br>

        <label>Email:</label>
        <input type="email" name="mail" required><br><br>

        <label>Gender:</label>
        <input type="radio" name="gender" value="male"> Male
        <input type="radio" name="gender" value="female"> Female<br><br>

        <input type="submit" value="Register">
    </form>

    <br>

    <a href="/login">Already registered? Login here</a>
</body>
</html>
