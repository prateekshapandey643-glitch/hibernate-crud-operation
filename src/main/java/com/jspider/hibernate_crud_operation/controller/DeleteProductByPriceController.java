package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;

public class DeleteProductByPriceController {
	public static void main(String[] args) {
		boolean b=new ProductDao().deleteProductByPriceDao(112);
		String msg=b?"deleted":"check your price";
		System.out.println(msg);
	}

}
