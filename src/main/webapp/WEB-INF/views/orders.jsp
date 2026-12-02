<%@ page contentType="text/html; charset=UTF-8" language="java"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fn" uri="jakarta.tags.functions" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <title>FABORIS</title>
</head>
<body>
    <%@ include file="header.jsp" %>
    <main class="orders-container">
        <c:choose>
            <c:when test="${empty orders}">
                <div class="empty-orders">
                    <p>У вас пока нет заказов.</p>
                    <a href="${pageContext.request.contextPath}/">Перейти в каталог</a>
                </div>
            </c:when>
            <c:otherwise>
                <div class="orders-section">
                    <h2>Актуальные</h2>
                    <c:set var="hasActive" value="false" />

                    <c:forEach var="order" items="${orders}">
                        <c:if test="${order.status == 'NEW' || order.status == 'PROCESS'}">
                            <c:set var="hasActive" value="true" />
                            <div class="order-card active-order">
                                <div class="order-header">
                                    <span class="order-id">Заказ #<c:out value="${order.id}" /></span>
                                    <span class="order-date">
                                        <c:out value="${order.createdAt}" />
                                    </span>
                                    <span class="order-status status-active">
                                        <c:out value="${order.status}" />
                                    </span>
                                </div>
                                <div class="order-details">
                                    <p><b>Сумма:</b> <c:out value="${order.totalPrice}" /> BYN</p>
                                    <p><b>Адрес:</b> <c:out value="${order.address}" /></p>
                                </div>
                            </div>
                        </c:if>
                    </c:forEach>

                    <c:if test="${not hasActive}">
                        <p class="no-orders-text">У вас нет активных заказов.</p>
                    </c:if>
                </div>

                <div class="orders-section">
                    <h2>История</h2>
                    <c:set var="hasHistory" value="false" />

                    <c:forEach var="order" items="${orders}">
                        <c:if test="${order.status != 'NEW' && order.status != 'PROCESS'}">
                            <c:set var="hasHistory" value="true" />
                            <div class="order-card history-order">
                                <div class="order-header">
                                    <span class="order-id">Заказ #<c:out value="${order.id}" /></span>
                                    <span class="order-date">
                                        <c:out value="${order.createdAt}" />
                                    </span>
                                    <span class="order-status status-history">
                                        <c:out value="${order.status}" />
                                    </span>
                                </div>
                                <div class="order-details">
                                    <p><b>Сумма:</b> <c:out value="${order.totalPrice}" /> BYN</p>
                                    <p><b>Адрес:</b> <c:out value="${order.address}" /></p>
                                </div>
                            </div>
                        </c:if>
                    </c:forEach>

                    <c:if test="${not hasHistory}">
                        <p class="no-orders-text">Вы ещё не завершили ни одного заказа.</p>
                    </c:if>
                </div>
            </c:otherwise>
        </c:choose>
    </main>
</body>
</html>