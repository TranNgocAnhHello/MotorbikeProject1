<%-- Document : Update Created on : 11 Mar 2026, 3:16:05 pm Author : PV --%>

    <%@page contentType="text/html" pageEncoding="UTF-8" %>
        <%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
            <!DOCTYPE html>
            <html>

            <head>
                <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
                <title>Motorbike</title>
                <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
            </head>

            <body class="body-update">
                <jsp:include page="nav.jsp" />
                <div class="container update-wrap">
                    <div class="update-card">
                        <div class="update-header">
                            <h2 class="title-update">Update information motorbike</h2>
                        </div>

                        <form action="MotorbikeUpdate" method="post" class="form-box update-form">
                            <input type="hidden" name="id" value="${m.motorbikeID}">

                            <div class="form-group">
                                <label>Type</label>
                                <input type="text" name="type" value="${m.type}" required>
                            </div>
                            <div class="form-group">
                                <label>Brand</label>
                                <input type="text" name="brand" value="${m.brand}" required>
                            </div>
                            <div class="form-group">
                                <label>Description</label>
                                <input type="text" name="description" value="${m.description}" required>
                            </div>
                            <div class="form-group">
                                <label>Model Year</label>
                                <input type="text" name="modelYear" value="${m.modelYear}" required>
                            </div>
                            <div class="form-group">
                                <label>Price</label>
                                <input type="text" step="0.01" name="pricePerDay" value="${m.pricePerDay}" required>
                            </div>
                            <div class="form-group">
                                <label>Image</label>
                                <input type="text" name="image" value="${m.image}" required>
                            </div>
                            <div class="form-group">
                                <label>Plate Number</label>
                                <input type="text" name="plateNumber" value="${m.plateNumber}" required>
                            </div>

                            <div class="buttons">
                                <button type="submit">Save changes</button>
                                <a href="${pageContext.request.contextPath}/MotorbikeList">Cancel</a>
                            </div>
                        </form>
                    </div>
                </div>
            </body>

            </html>
