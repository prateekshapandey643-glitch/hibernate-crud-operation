package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;

public class DeleteProdcutByIdController {
	public static void main(String[] args) {
		boolean b=new ProductDao().deleteProductByIdDao(103);
		String msg=b?"deleted":"check id, not deleted";
		System.out.println(msg);
	}
	

}
