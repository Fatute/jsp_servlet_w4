<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Murach's Java Servlets and JSP</title>
        <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    </head>
    <body>
        <h1>List of albums</h1>

        <p>User Email: <c:out value='${cookie.userEmail.value}'/></p>

        <c:if test="${cookie.firstNameCookie.value != null}">
            <p>Welcome back, <c:out value='${cookie.firstNameCookie.value}'/></p>
        </c:if>

        <p>
            <a href="download?action=checkUser&amp;productCode=1">
                86 (the band) - True Life Songs and Pictures
            </a><br>

            <a href="download?action=checkUser&amp;productCode=2">
                Paddlefoot - The First CD
            </a><br>

            <a href="download?action=checkUser&amp;productCode=3">
                Paddlefoot - The Second CD
            </a><br>

            <a href="download?action=checkUser&amp;productCode=4">
                Joe Rut - Genuine Wood Grained Finish
            </a>
        </p>

        <p><a href="${pageContext.request.contextPath}/index.html">&larr; Back to Main Menu</a></p>
    </body>
</html>
