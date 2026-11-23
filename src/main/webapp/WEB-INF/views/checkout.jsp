<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
<head>
    <title>FABORIS</title>
</head>
<body>
    <%@ include file="header.jsp" %>
    <main class="checkout">
        <div class="checkout-container">
            <c:if test="${not empty cart}">
                <div>
                    <b>Ваш заказ состоит из:</b><br><br>
                    <div class="checkout-item">
                        <c:forEach var="item" items="${cart.items}">
                            <div>
                            – <b><c:out value="${item.productName}" /></b> |
                            <c:out value="${item.quantity}" /> Шт<br>
                            <b
                                style="color: darkgreen">
                                <c:out value="${item.productPrice}" />
                            </b> BYN
                            </div>
                        </c:forEach>
                    </div><br>
                        <span>Итоговая цена:
                            <b style="color: darkgreen">
                                <c:out value="${cart.totalPrice}" />
                            </b> BYN
                        </span><br><br>
                </div>
                <form method="post" action="${pageContext.request.contextPath}/cart/checkout-check">
                    <legend>Адрес доставки:</legend>
                    <input
                        name="address"
                        type="text"
                        max=255
                        placeholder="Обл. г. ул. дом/корпус"
                        required>
                    <c:if test="${not empty checkoutError}">
                        <span class="red-notification">
                            <c:out value="${checkoutError}" />
                        </span>
                    </c:if>
                    <select name="paymentType" disabled>
                        <option>
                            Оплата при получении
                        </option>
                    </select>
                    <button type="submit" class="button">Оформить</button>
                </form>
            </c:if>
        </div>
    </main>
</body>
</html>