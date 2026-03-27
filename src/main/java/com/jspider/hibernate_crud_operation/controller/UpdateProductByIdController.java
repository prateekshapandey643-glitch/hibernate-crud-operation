package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.entity.Product;

public class UpdateProductByIdController {
	public static void main(String[] args) {
		Product product=new ProductDao().updateProductByIdDao(29, 334);
		System.out.println("update product price is below");
		System.out.println(product);
	}

}
