<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="models.Rental" %>
<%@page import="java.util.List" %>
<%@page import="java.util.ArrayList" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Booking Details</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>
    <body class="booking-body">
        <div class="container booking-container">
            <div class="booking-header">
                <h2>Booking Details</h2>
            </div>
            <table class="booking-table">
                <tr>
                    <th>RentalID</th>
                    <th>Motorbike Name</th>
                    <th>Total Day</th>
                    <th>Price per day</th>
                    <th>Total Amount</th>
                </tr>
                <c:if test="${requestScope.rentalDetails != null && !requestScope.rentalDetails.isEmpty()}">
                    <c:forEach var="r" items="${requestScope.rentalDetails}">
                        <fmt:formatNumber value="${r.pricePerDay}" pattern="#,###" var="priceText" />
                        <fmt:formatNumber value="${r.totalAmount}" pattern="#,###" var="amountText" />
                        <tr>
                            <td>${r.rentalID}</td>
                            <td>${r.getMotorbike().getDescription()}</td>
                            <td>${r.totalDay}</td>
                            <td>${fn:replace(priceText, ',', '.')}Đ</td>
                            <td>${fn:replace(amountText, ',', '.')}Đ</td>
                        </tr>
                    </c:forEach>
                </c:if>
            </table>
            <div class="back-link-wrapper">
                <a href="${pageContext.request.contextPath}/MyBookingsList" class="btn-detail">← Back to MyBookings</a>
            </div>
        </div>
    </body>
</html>
