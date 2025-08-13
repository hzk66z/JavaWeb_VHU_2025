<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<link rel="stylesheet" href="login.css">
<title>Quản lý sản phẩm</title>
</head>
<body>
	<div class="container">

		<div style="position: absolute; top: 10px; right: 30px;">
			Xin chào <span style="color: red;"><c:out 
			value="${sessionScope.username}" /></span>, <a href="logout" style="color: blue;">Logout</a>
		</div>

		<!-- Form thêm sản phẩm -->
		<div class="add-product">
			<h3>Thêm sản phẩm mới</h3>
			<form action="product" method="post">
				<label>Tên sản phẩm</label>
				<!-- ⚠ Sửa name -->
				<input type="text" name="productName"
					placeholder="Nhập tên sản phẩm" required /> <label>Giá sản
					phẩm</label>
				<!-- ⚠ Sửa name -->
				<input type="text" name="productPrice" placeholder="Nhập giá bán"
					required />

				<button type="submit" class="btn-add">Thêm sản phẩm</button>
			</form>
			<c:if test="${not empty sessionScope.error}">
				<p style="color: red">${sessionScope.error}</p>
			</c:if>
		</div>

		<!-- Danh sách sản phẩm -->
		<div class="product-list">
			<h3>Danh sách sản phẩm</h3>
			<table>
				<thead>
					<tr>
						<th>STT</th>
						<th>Tên sản phẩm</th>
						<th>Giá</th>
						<th>Thao tác</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="product" items="${products}" varStatus="status">
						<tr>
							<td>${status.index + 1}</td>
							<td>${product.name}</td>
							<td>$${product.price}</td>

							<td>
								<form action="product" method="post" style="display: inline;">
									<input type="hidden" name="deleteId" value="${product.id}" />

									<button type="submit"
										onclick="return confirm('Bạn có chắc chắn muốn xoá sản phẩm này?')">Xoá</button>
								</form>
							</td>
						</tr>
					</c:forEach>

					<c:if test="${empty products}">
						<tr>
							<td colspan="4" style="text-align: center;">Không có sản
								phẩm nào</td>
						</tr>
					</c:if>
				</tbody>
			</table>
		</div>
	</div><br>

</body>
</html>
