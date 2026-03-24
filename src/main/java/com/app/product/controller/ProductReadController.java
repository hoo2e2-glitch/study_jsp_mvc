package com.app.product.controller;

import java.io.IOException;
import java.util.Optional;

import javax.el.PropertyNotFoundException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.VO.ProductVO;
import com.app.dao.ProductDAO;

public class ProductReadController implements Action {

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		Result result = new Result();
		ProductDAO productDAO = new ProductDAO();
		
		Long id = Long.parseLong(req.getParameter("id"));
		Optional<ProductVO> foundProduct = productDAO.select(id);
//		유저가 없으면 예외 던짐
//		foundProduct.orElseThrow(() -> {throw new PropertyNotFoundException("상품못찾음");});
		ProductVO product = foundProduct.orElseThrow(PropertyNotFoundException::new);
		req.setAttribute("product", product);
		
		result.setPath("/read.jsp");
		return result;
	}

}
