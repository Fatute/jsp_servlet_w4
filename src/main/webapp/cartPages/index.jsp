<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlet and JSP - CD List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>CD List</h1><br>

    <table>
        <tr>
            <th>Description</th>
            <th>Price</th>
            <th></th>
        </tr>

        <c:forEach var="product" items="${products}">
            <tr>
                <td><c:out value="${product.description}"/></td>
                <td class="price">$ ${product.price}</td>
                <td>
                    <form action="${pageContext.request.contextPath}/cart" method="post">
                        <input type="hidden" name="action" value="AddToCart">
                        <input type="hidden" name="productCode" value="<c:out value='${product.code}'/>">
                        <input type="submit" value="Add To Cart">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <p><a href="${pageContext.request.contextPath}/index.html">&larr; Back to Main Menu</a></p>
</body>
</html>
