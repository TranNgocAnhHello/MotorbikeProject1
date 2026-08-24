<%@page contentType="text/html" pageEncoding="UTF-8" %>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Đăng nhập - Motorbike Rental System</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/static/styles.css">
</head>
<body class="login-body">

    <div class="login-container">
        
        <!-- NỬA BÊN TRÁI: BOX DANH SÁCH XE MÁY -->
        <div class="bike-list-section">
            <h2>Dòng Xe Sẵn Có</h2>
            <p class="subtitle">Danh sách xe máy hiện đang cho thuê tại hệ thống</p>
            
            <div class="bike-scroll-box">
                <c:if test="${not empty bikeList}">
                    <c:forEach var="bike" items="${bikeList}">
                        <div class="bike-item">
                            <span>${bike.name}</span>
                            <span class="badge">${bike.type}</span>
                        </div>
                    </c:forEach>
                </c:if>

                <c:if test="${empty bikeList}">
                    <div class="bike-item">Honda AirBlade 125cc <span class="badge"></span></div>
                    <div class="bike-item">Yamaha Sirius 110cc <span class="badge"></span></div>
                    <div class="bike-item">Honda Vision 110cc <span class="badge"></span></div>
                    <div class="bike-item">Honda Wave Alpha 110cc <span class="badge"></span></div>
                    <div class="bike-item">Honda SH Mode 125cc <span class="badge"></span></div>
                    <div class="bike-item">Yamaha Exciter 155 VVA <span class="badge"></span></div>
                    <div class="bike-item">Honda Winner X 150cc <span class="badge"></span></div>
                    <div class="bike-item">Yamaha Janus 125cc <span class="badge"></span></div>
                    <div class="bike-item">Honda Lead 125cc <span class="badge"></span></div>
                    <div class="bike-item">Piaggio Vespa Primavera <span class="badge"></span></div>
                    <div class="bike-item">Suzuki Satria F150 <span class="badge"></span></div>
                </c:if>
            </div>
        </div>

        <!-- NỬA BÊN PHẢI: FORM ĐĂNG NHẬP -->
        <div class="login-form-section">
            <h1>Đăng Nhập</h1>
            <p class="login-subtitle">Nhập thông tin tài khoản của bạn để tiếp tục</p>

            <!-- TRỎ CHÍNH XÁC VỀ LoginController -->
            <form action="${pageContext.request.contextPath}/Login" method="POST">
                <div class="form-group">
                    <label for="username">Tên đăng nhập</label>
                    <input type="text" id="username" name="username" placeholder="Nhập username..." required autocomplete="off">
                </div>

                <div class="form-group">
                    <label for="password">Mật khẩu</label>
                    <input type="password" id="password" name="password" placeholder="Nhập mật khẩu..." required>
                </div>

                <button type="submit" class="btn-login">Đăng nhập</button>

                <c:if test="${not empty error}">
                    <p class="error-msg">${error}</p>
                </c:if>
            </form>

            <div class="register-link">
                Chưa có tài khoản? <a href="Register.jsp">Đăng ký ngay</a>
            </div>
        </div>

    </div>

</body>
</html>
