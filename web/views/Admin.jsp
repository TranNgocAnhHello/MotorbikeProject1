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
        <title>Motorbike List</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>
    <body class="admin-body">
        <jsp:include page="nav.jsp" />
        <div class="container admin-container">
            <h4 class="admin-title">Account: <c:out value="${requestScope.username}" /></h4>
            <h4 class="admin-title">List of Motorbikes:</h4>
            <a href="${pageContext.request.contextPath}/views/Insert.jsp" class="btn-action btnAdd">+ Add New Motorbike</a>

            <table class="admin-table">
                <tr>
                    <th>MotorbikeID</th>
                    <th>Type</th>
                    <th>Brand</th>
                    <th>Description</th>
                    <th>Model Year</th>
                    <th>Price per day</th>
                    <th>Image</th>
                    <th>Action</th>
                </tr>
                <c:if test="${requestScope.motorbikes != null && !requestScope.motorbikes.isEmpty()}">
                    <c:forEach var="m" items="${requestScope.motorbikes}">
                        <fmt:formatNumber value="${m.pricePerDay}" pattern="#,###" var="priceText" />
                        <tr>
                            <td>${m.motorbikeID}</td>
                            <td>${m.type}</td>
                            <td>${m.brand}</td>
                            <td>
                                ${m.description}
                                <div class="plate-number-sub">${m.plateNumber}</div>
                            </td>
                            <td>${m.modelYear}</td>
                            <td>${fn:replace(priceText, ',', '.')}Đ</td>
                            <td>
                                <img src="${m.image}" alt="${m.brand}" />
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/MotorbikeUpdate?id=${m.motorbikeID}" class="btn-action btnUpdate">Update</a>
                                <a href="${pageContext.request.contextPath}/MotorbikeDelete?id=${m.motorbikeID}" class="btn-action btnDelete">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </c:if>
            </table>
        </div>
    </body>
</html>
