package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.entity.Product;

public class GetProductByIdController {
	public static void main(String[] args) {
		ProductDao dao=new ProductDao();
		Product product=dao.GetProductByIdDao(101);
		if(product!=null) {
			System.out.println(product);
		}else {
			System.out.println("Something-went wrong check your id");
		}
	}

}