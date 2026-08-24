<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="models.Motorbike" %>
<%@page import="java.util.List" %>
<%@page import="java.util.ArrayList" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/functions" prefix="fn" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Booking</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>
    <body class="search-body">
        <jsp:include page="navCustomer.jsp"/>

        <c:set var="brand" value="${empty requestScope.brand ? '' : requestScope.brand}" />
        <c:set var="type" value="${empty requestScope.type ? '' : requestScope.type}" />
        <c:set var="modelYear" value="${empty requestScope.modelYear ? 0 : requestScope.modelYear}" />

        <div class="container main-layout">
            <div class="quick-search">
                <form action="MotorbikeSearch" method="POST">
                    <div class="form-group">
                        <label>Brand:</label>
                        <select name="brand">
                            <option value="VinFast" ${brand eq 'VinFast' ? 'selected' : ''}>VinFast</option>
                            <option value="Honda" ${brand eq 'Honda' ? 'selected' : ''}>Honda</option>
                            <option value="Yamaha" ${brand eq 'Yamaha' ? 'selected' : ''}>Yamaha</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Type:</label>
                        <select name="type">
                            <option value="Electric" ${type eq 'Electric' ? 'selected' : ''}>Electric</option>
                            <option value="Petrol" ${type eq 'Petrol' ? 'selected' : ''}>Petrol</option>
                        </select>
                    </div>
                    <div class="form-group">
                        <label>Model Year:</label>
                        <select name="modelYear">
                            <option value="">Any</option>
                            <option value="2021" ${modelYear == 2021 ? 'selected' : ''}>2021</option>
                            <option value="2022" ${modelYear == 2022 ? 'selected' : ''}>2022</option>
                            <option value="2023" ${modelYear == 2023 ? 'selected' : ''}>2023</option>
                            <option value="2024" ${modelYear == 2024 ? 'selected' : ''}>2024</option>
                            <option value="2025" ${modelYear == 2025 ? 'selected' : ''}>2025</option>
                        </select>
                    </div>
                    <input type="submit" value="SEARCH" class="search-btn">
                </form>
            </div>

            <div class="results">
                <c:if test="${not empty requestScope.error}">
                    <h2>${requestScope.error}</h2>
                </c:if>

                <c:choose>
                    <c:when test="${not empty sessionScope.bookingSuccess}">
                        <div class="booking-success-wrap">
                            <h2 class="booking-success-message">
                                Booking Successfully!
                            </h2>
                            <c:remove var="bookingSuccess" scope="session" />
                        </div>
                    </c:when>

                    <c:when test="${requestScope.searchMotorbikes != null && !requestScope.searchMotorbikes.isEmpty()}">
                        <h3>Search Results</h3>
                        <form action="MotorbikeBooking" method="POST">
                            <table class="booking-date-table">
                                <tr>
                                    <td>Start Time:</td>
                                    <td><input type="date" name="startTime" class="date-input"></td>
                                </tr>
                                <tr>
                                    <td>End Time:</td>
                                    <td><input type="date" name="endTime" class="date-input"></td>
                                </tr>
                            </table>
                            <c:forEach var="m" items="${requestScope.searchMotorbikes}">
                                <fmt:formatNumber value="${m.pricePerDay}" pattern="#,###" var="priceText" />
                                <div class="result-card">
                                    <input type="checkbox" name="motorbikeID" value="${m.motorbikeID}" class="motorbike-checkbox">
                                    <img src="${m.image}" alt="${m.description}">
                                    <div class="car-info">
                                        <h3>${m.description}</h3>
                                        Plate: ${m.plateNumber}<br>
                                        Price: ${fn:replace(priceText, ',', '.')}Đ<br>
                                        Type: ${m.type} <br>
                                        Year: ${m.modelYear}
                                    </div>
                                </div>
                            </c:forEach>
                            <div class="booking-submit-box">
                                <button type="submit" class="btn-book-submit">Book Now</button>
                            </div>
                        </form>
                    </c:when>

                    <c:otherwise>
                        <h3>Motorbike List</h3>
                        <form action="MotorbikeBooking" method="POST">
                            <table class="booking-date-table">
                                <tr>
                                    <td>Start Time:</td>
                                    <td><input type="date" name="startTime" class="date-input"></td>
                                </tr>
                                <tr>
                                    <td>End Time:</td>
                                    <td><input type="date" name="endTime" class="date-input"></td>
                                </tr>
                            </table>
                            <c:if test="${requestScope.motorbikes != null && !requestScope.motorbikes.isEmpty()}">
                                <c:forEach var="m" items="${requestScope.motorbikes}">
                                    <fmt:formatNumber value="${m.pricePerDay}" pattern="#,###" var="priceText" />
                                    <div class="result-card">
                                        <input type="checkbox" name="motorbikeID" value="${m.motorbikeID}" class="motorbike-checkbox">
                                        <img src="${m.image}" alt="${m.description}">
                                        <div class="car-info">
                                            <h3>${m.description}</h3>
                                            Plate: ${m.plateNumber}<br>
                                            Price: ${fn:replace(priceText, ',', '.')}Đ<br>
                                            Type: ${m.type} <br>
                                            Year: ${m.modelYear}
                                        </div>
                                    </div>
                                </c:forEach>
                            </c:if>
                            <div class="booking-submit-box">
                                <button type="submit" class="btn-book-submit">Book Now</button>
                            </div>
                        </form>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </body>
</html>