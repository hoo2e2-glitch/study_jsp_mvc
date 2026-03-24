<%@page import="com.app.VO.ProductVO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품수정</title>
</head>
<body>

	<% 
		ProductVO product = (ProductVO)request.getAttribute("product");
	
	%>

	<form action="/mvc/update-ok.product" method="post">
		<input name="id" type="hidden" value="<%=product.getId()%>" >
		<label>
			<div>
				<span>상품명</span>
				<input name="productName" value=<%=product.getProductName() %>/>
			</div>
		</label>
		<label>
			<div>
				<span>상품가격</span>
				<input name="productPrice" value=<%=product.getProductPrice() %>/>
			</div>
		</label>
		<label>
			<div>
				<span>상품재고</span>
				<input name="productStock" value=<%=product.getProductStock() %> />
				
			</div>
		</label>
	
	</form>


</body>
</html>