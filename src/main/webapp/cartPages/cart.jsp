<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Murach's Java Servlet and JSP - Your Cart</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css" type="text/css"/>
</head>
<body>
    <h1>Your cart</h1><br>

    <table>
        <tr>
            <th>Quantity</th>
            <th>Description</th>
            <th>Price</th>
            <th>Amount</th>
            <th></th>
        </tr>

        <c:forEach var="item" items="${sessionScope.cart.items}">
            <tr>
                <td>
                    <form action="${pageContext.request.contextPath}/cart" method="post">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                        <input type="number" name="quantity" value="<c:out value='${item.quantity}'/>" min="0">
                        <input type="submit" value="Update">
                    </form>
                </td>
                <td><c:out value="${item.product.description}"/></td>
                <td>$ ${item.product.price}</td>
                <td>$ ${item.total}</td>
                <td>
                    <form action="${pageContext.request.contextPath}/cart" method="post">
                        <input type="hidden" name="action" value="update">
                        <input type="hidden" name="productCode" value="<c:out value='${item.product.code}'/>">
                        <input type="hidden" name="quantity" value="0">
                        <input type="submit" value="Remove Item">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <c:choose>
        <c:when test="${empty sessionScope.cart or sessionScope.cart.count == 0}">
            <p>Your cart is empty.</p>
        </c:when>
        <c:when test="${sessionScope.cart.count == 1}">
            <p>You have 1 item in your cart.</p>
        </c:when>
        <c:otherwise>
            <p>You have <c:out value="${sessionScope.cart.count}"/> items in your cart.</p>
        </c:otherwise>
    </c:choose>

    <p><b>Total:</b> <i>$ <c:out value="${empty sessionScope.cart ? '0.00' : sessionScope.cart.total}"/></i></p>
    <p><b>To change the quantity</b>, enter the new quantity and click on the Update button.</p>

    <form action="${pageContext.request.contextPath}/cart" method="get">
        <input type="hidden" name="action" value="checkout">
        <input type="submit" value="Checkout">
    </form>

    <form action="${pageContext.request.contextPath}/cart" method="get">
        <input type="hidden" name="action" value="continue">
        <input type="submit" value="Continue shopping">
    </form>

    <p><a href="${pageContext.request.contextPath}/index.html">&larr; Back to Main Menu</a></p>
</body>
</html>
