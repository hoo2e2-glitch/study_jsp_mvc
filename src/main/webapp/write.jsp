<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>상품등록페이지</title>
</head>
<body>

	<form action="/mvc/write-ok.product" method="post">
		<label>
			<div>
				<span>상품명</span>
				<input name="productName" />
			</div>
		</label>
		<label>
			<div>
				<span>상품가격</span>
				<input name="productPrice" />
			</div>
		</label>
		<label>
			<div>
				<span>상품재고</span>
				<input name="productStock" />
			</div>
		</label>
		
		<button type="submit">등록하기</button>
	
	</form>


</body>
</html>