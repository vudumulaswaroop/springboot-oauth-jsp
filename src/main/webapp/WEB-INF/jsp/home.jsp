<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Home</title>
</head>
<body>
    <h1>Welcome to the Home Page</h1>
    <p>You are logged in as: ${user.name}</p>
    <p>Your roles: ${user.roles}</p>
    <a href="/logout">Logout</a>
</body>
</html>