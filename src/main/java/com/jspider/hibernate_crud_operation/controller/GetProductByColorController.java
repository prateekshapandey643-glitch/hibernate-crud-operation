package com.jspider.hibernate_crud_operation.controller;

import java.util.List;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.entity.Product;

public class GetProductByColorController {
	public static void main(String[] args) {
		List<Product> products=new ProductDao().getProductByColor("black");
		if(products.size()>0) {
		   products.forEach(a->System.out.println(a));
	}else {
		System.out.println("goven color is not available");
		
	}}

}
