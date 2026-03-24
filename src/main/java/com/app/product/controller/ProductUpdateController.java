package com.app.product.controller;

import java.io.IOException;

import javax.el.PropertyNotFoundException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.dao.ProductDAO;

public class ProductUpdateController implements Action {
//	강제성 부여하려고 result 넣고

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		// TODO Auto-generated method stub
		Result result = new Result();
		ProductDAO productDAO = new ProductDAO();
		
		Long id = Long.parseLong(req.getParameter("id"));
		req.setAttribute("product", productDAO.select(id).orElseThrow(PropertyNotFoundException::new));
//		productDAO.select(id).orElseThrow(PropertyNotFoundException::new);
		
//		업데이트 페이지 이동 forword 어디로
		result.setPath("/update.jsp");
		
		
		return result;
	}

}
