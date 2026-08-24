<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page isELIgnored="false"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Add New Motorbike</title>
        <link rel="stylesheet" href="${pageContext.request.contextPath}/static/styles.css?v=2026_FINAL" />
    </head>
    <body class="insert-body">
        <jsp:include page="nav.jsp" />

        <div class="container insert-wrap">
            <div class="insert-card">
                <div class="insert-header">
                    <h2 class="title-insert">Add New Motorbike</h2>
                    <p class="subtitle-insert">Nhập thông tin xe máy mới để thêm vào hệ thống</p>
                </div>
                
                <form action="${pageContext.request.contextPath}/MotorbikeInsertController"
                      method="POST"
                      enctype="multipart/form-data"
                      class="insert-form">

                    <div class="form-grid">
                        <div class="form-group">
                            <label for="type">Loại xe (Type)</label>
                            <input type="text" id="type" name="type" placeholder="Nhập loại xe (e.g. Xe ga, Xe số...)" required />
                        </div>

                        <div class="form-group">
                            <label for="brand">Hãng xe (Brand)</label>
                            <input type="text" id="brand" name="brand" placeholder="Nhập hãng xe (e.g. Honda, Yamaha...)" required />
                        </div>

                        <div class="form-group full-width">
                            <label for="description">Mô tả (Description)</label>
                            <input type="text" id="description" name="description" placeholder="Nhập mô tả chi tiết..." required />
                        </div>

                        <div class="form-group">
                            <label for="modelYear">Năm sản xuất (Model Year)</label>
                            <input type="number" id="modelYear" name="modelYear" min="2000" max="2026" placeholder="2024" required />
                        </div>

                        <div class="form-group">
                            <label for="pricePerDay">Giá thuê / ngày (VNĐ)</label>
                            <input type="number" id="pricePerDay" name="pricePerDay" min="0" placeholder="150000" required />
                        </div>

                        <div class="form-group full-width">
                            <label for="plateNumber">Biển số xe (Plate Number)</label>
                            <input type="text" id="plateNumber" name="plateNumber" placeholder="27-B1-123.45" required />
                        </div>

                        <div class="form-group full-width">
                            <label for="imageFile">Hình ảnh xe (Upload Image)</label>
                            <div class="file-upload-box">
                                <input type="file" name="imageFile" id="imageFile" accept="image/*"
                                       onchange="previewImage(event)" required />
                                <div class="file-upload-content">
                                    <div class="upload-icon">📷</div>
                                    <span class="file-upload-text">Chọn tệp hình ảnh xe</span>
                                    <span class="file-upload-sub" id="fileNameDisplay">Định dạng PNG, JPG, WEBP</span>
                                </div>
                            </div>
                            <div class="image-preview-wrapper image-preview-hidden" id="previewContainer">
                                <span class="preview-label">Ảnh đã chọn xem trước:</span>
                                <img id="imagePreview" src="#" alt="Motorbike Preview" />
                            </div>
                        </div>
                    </div>

                    <div class="buttons">
                        <button type="submit" class="btn-save">Lưu thông tin xe</button>
                        <a href="${pageContext.request.contextPath}/MotorbikeList" class="btn-cancel">Hủy bỏ</a>
                    </div>
                </form>
            </div>
        </div>

        <script>
            function previewImage(event) {
                var file = event.target.files && event.target.files[0];
                if (file) {
                    var reader = new FileReader();
                    reader.onload = function(e) {
                        var output = document.getElementById('imagePreview');
                        var container = document.getElementById('previewContainer');
                        var fileNameDisplay = document.getElementById('fileNameDisplay');
                        
                        output.src = e.target.result;
                        container.classList.remove('image-preview-hidden');
                        container.classList.add('active');
                        fileNameDisplay.textContent = 'Đã chọn: ' + file.name;
                    };
                    reader.readAsDataURL(file);
                }
            }
        </script>
    </body>
</html>
