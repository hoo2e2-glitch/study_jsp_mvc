package com.app.product.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.VO.ProductVO;
import com.app.dao.ProductDAO;

public class ProductWriteOkController implements Action {

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		Result result = new Result();
		
		
		
		ProductDAO productDAO = new ProductDAO();
		ProductVO productvo = new ProductVO();
		
		productvo.setProductName(req.getParameter("productName"));
		productvo.setProductPrice(Integer.parseInt(req.getParameter("productPrice")));
		productvo.setProductStock(Integer.parseInt(req.getParameter("productStock")));
		
		
		productDAO.insert(productvo);
		
		
//		어디로
		result.setPath("list.product");
//		어떻게
		result.setRedirect(true);
		
		return result;
	}

}
