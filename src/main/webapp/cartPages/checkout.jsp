<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlet and JSP - Checkout</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1 style="color: teal; font-family: 'Times New Roman', serif; font-size: 20px; font-weight: bold;">THANKS YOU!!!</h1>
    <p><a href="${pageContext.request.contextPath}/cart?action=shop">Continue Shopping</a> | <a href="${pageContext.request.contextPath}/index.html">Back to Main Menu</a></p>
</body>
</html>
