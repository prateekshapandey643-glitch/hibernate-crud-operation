package com.jspider.hibernate_crud_operation.controller;

import java.time.LocalDate;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.entity.Product;

public class InsertProductController {
	public static void main(String[] args) {
		Product product=new Product();
		product.setId(103);
		product.setName("Oreo");
		product.setColor("Brown");
		product.setMfd(LocalDate.parse("2021-02-02"));
		product.setExpd(LocalDate.parse("2026-02-02"));
		product.setPrice(35);
		ProductDao dao=new ProductDao();
		dao.saveProductDao(product);
	}

}
