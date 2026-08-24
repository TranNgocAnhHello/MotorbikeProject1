<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="models.Rental" %>
<%@page import="java.util.List" %>
<%@page import="java.util.ArrayList" %>
<%@page import="java.util.Date" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>My Bookings - Rental Management</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>
    <body class="booking-body">
        <c:if test="${requestScope.roleID == 1}">
            <jsp:include page="nav.jsp" />
        </c:if>
        <c:if test="${requestScope.roleID == 2}">
            <jsp:include page="navCustomer.jsp" />
        </c:if>

        <div class="container booking-container">
            <div class="booking-header">
                <h2>Manage Rental Requests</h2>
            </div>

            <table class="booking-table">
                <thead>
                    <tr>
                        <th>Rental ID</th>
                        <th>Start Time</th>
                        <th>End Time</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:if test="${requestScope.rentals != null && !requestScope.rentals.isEmpty()}">
                        <c:forEach var="r" items="${requestScope.rentals}">
                            <tr>
                                <td><strong>#${r.rentalID}</strong></td>
                                <td>${r.startTime}</td>
                                <td>${r.endTime}</td>
                                <td>
                                    <span class="status-badge status-${r.status.toLowerCase()}">
                                        ${r.status}
                                    </span>
                                </td>
                                <td>
                                    <div class="btn-group">
                                        <c:if test="${requestScope.roleID == 1}">
                                            <c:choose>
                                                <c:when test="${r.status == 'PENDING'}">
                                                    <a href="${pageContext.request.contextPath}/MotorbikeBooking?id=${r.rentalID}&mod=1" class="btn-status btn-approve">APPROVE</a>
                                                    <a href="${pageContext.request.contextPath}/MotorbikeBooking?id=${r.rentalID}&mod=2" class="btn-status btn-reject">REJECT</a>
                                                </c:when>
                                                <c:otherwise>
                                                    <span class="no-actions-text">No actions</span>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:if>

                                        <c:if test="${requestScope.roleID == 2}">
                                            <a href="${pageContext.request.contextPath}/MyBookingDetail?id=${r.rentalID}" class="btn-detail">View Detail -&gt;</a>
                                        </c:if>
                                    </div>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:if>
                </tbody>
            </table>
        </div>
    </body>
</html>
