<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href = "${pageContext.request.contextPath}/css/style.css">
    <title>FABORIS</title>
</head>
<body>
    <%@ include file="header.jsp" %>
    <main class="profile-container">

        <c:if test="${not empty info}" >
            <div class="profile-info">
                <span class="green-notification">
                    <c:out value="${info}" />
                </span><br><br>
            </div>
        </c:if>

        <c:if test="${not empty user}">
        <div class="profile-info">
            <b><c:out value="${user.userRole.toString()}:"/></b> <c:out value="${user.userName}"/>
        </div>
        <div>
            <span>
                <b>Ваш ID:</b> <c:out value="${user.userId}" />
            </span>
        </div>
        <div>
            <span>
                <b>Ваша почта:</b> <c:out value="${user.userEmail}" />
            </span>
        </div>

        <c:if test="${not empty order}">
            <div class="profile-order-container">
                <b>Крайний заказ:</b>
                <span><b>Номер: </b><c:out value="#${order.id}"/></span>
                <span class="order-address"><b>Адрес: </b><c:out value="${order.address}"/></span>
                <span><b>Статус: </b><c:out value="${order.status.toString()}"/></span>
                <span><b>Стоимость: </b><span style="color: green; font-weight: bold"><c:out value="${order.totalPrice}"/></span> BYN</span>
            </div>
            <div>
                <form method="post", action="${pageContext.request.contextPath}/profile/orders">
                    <button class="button" type="submit">Мои заказы</button>
                </form>
            </div>
        </c:if>

        <div>
            <form method="post", action="${pageContext.request.contextPath}/profile/logout">
                <button class="out-account" type="submit">Выйти</button>
            </form>
        </div>
        </c:if>
    </main>
</body>
</html>