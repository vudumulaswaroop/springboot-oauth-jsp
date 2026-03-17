<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <h2>Login</h2>
    <form action="<c:url value='/oauth2/authorization/google'/>" method="get">
        <button type="submit">Login with Google</button>
    </form>
    <form action="<c:url value='/oauth2/authorization/github'/>" method="get">
        <button type="submit">Login with GitHub</button>
    </form>
    <c:if test="${not empty param.error}">
        <div class="error">Invalid username or password.</div>
    </c:if>
    <c:if test="${not empty param.logout}">
        <div class="success">You have been logged out successfully.</div>
    </c:if>
</body>
</html>