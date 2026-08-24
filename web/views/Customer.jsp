<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@page import="models.Motorbike" %>
<%@page import="java.util.List" %>
<%@page import="java.util.ArrayList" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>

    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Customer</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>

    <body class="customer-body">
        <div class="container customer-home">
            <div class="hero-panel">
                <div class="hero-copy">
                    <p class="hero-kicker">Motorbike Rental</p>
                    <h1>Hello ${requestScope.username}</h1>
                    <p class="hero-text">
                        Book a motorbike, track your rentals, and manage everything from one place.
                    </p>
                    <div class="hero-actions">
                        <a href="${pageContext.request.contextPath}/MotorbikeSearch" class="hero-btn hero-btn-primary">Booking Motorbike</a>
                        <a href="${pageContext.request.contextPath}/MyBookingsList" class="hero-btn hero-btn-secondary">My Bookings</a>
                    </div>
                </div>
                <div class="hero-side">
                    <div class="hero-visual">
                        <div class="hero-visual-orb orb-1"></div>
                        <div class="hero-visual-orb orb-2"></div>
                        <div class="hero-visual-card">
                            <span>Quick Access</span>
                            <strong>Search and book in a few clicks.</strong>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </body>

</html>
