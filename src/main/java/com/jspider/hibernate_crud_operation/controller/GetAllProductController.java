package com.jspider.hibernate_crud_operation.controller;

public class GetAllProductController {
	public static void main(String[] args) {
		new ProductDao()
		.getAllProductByDao()
		.forEach(System.out::println);
	}

}
