package com.ey.mapper;

import com.ey.dto.request.AddProductRequest;
import com.ey.dto.response.ProductResponse;
import com.ey.model.Product;

public class ProductMapper {
	
	// request to student
	public static Product AddProductToProduct(AddProductRequest req) {
		Product product = new Product();
		
		product.setProductType(req.getProductType());
		product.setBrand(req.getBrand());
		product.setModel(req.getModel());
		product.setPrice(req.getPrice());
	//	product.setQuantity(0);
		return product;
	}
	
	public static ProductResponse ProductToResponse(Product product) {
		ProductResponse response= new ProductResponse();
		response.setId(product.getId());
		response.setProductType(product.getProductType());
		response.setBrand(product.getBrand());
		response.setModel(product.getModel());
		response.setPrice(product.getPrice());
		response.setQuantity(product.getQuantity());
		
		return response;
	}
	

}
