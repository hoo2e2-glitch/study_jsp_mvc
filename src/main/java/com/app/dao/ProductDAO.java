package com.app.dao;

import java.util.List;
import java.util.Optional;

import org.apache.ibatis.session.SqlSession;

import com.app.VO.ProductVO;
import com.app.mybatis.config.MyBatisConfig;

public class ProductDAO {
	public SqlSession sqlSession;
	
	public ProductDAO() {
		sqlSession = MyBatisConfig.getSqlSessionFactory().openSession(true);
	};
	
	public void insert(ProductVO productVO) {
		sqlSession.insert("product.insert", productVO);
	};

	public List<ProductVO> selectAll() {
		List<ProductVO> products = sqlSession.selectList("product.selectAll");
		return products;
	};
	
	public Optional<ProductVO> select(Long id) {
		ProductVO prodeuct = sqlSession.selectOne("prouct.select", id);
		return Optional.ofNullable(prodeuct);
		
	}
	
	}
