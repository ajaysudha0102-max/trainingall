package com.ey.service;

import org.springframework.http.ResponseEntity;

import com.ey.dto.request.AddProductRequest;
import com.ey.dto.request.AddStockRequest;
import com.ey.dto.request.DispatchStockRequest;
import com.ey.dto.request.ProductUpdateRequest;

public interface ProductService {

	ResponseEntity<?> addProduct(AddProductRequest request);

	ResponseEntity<?> addStock(AddStockRequest request);

	ResponseEntity<?> dispatchStock(DispatchStockRequest request);

	ResponseEntity<?> getAllproducts();

	ResponseEntity<?> getProductById(int id);

	ResponseEntity<?> deleteProduct(int id);

	ResponseEntity<?> updateProduct(ProductUpdateRequest request);

	ResponseEntity<?> getLessQuantity(int quantity);


//	ResponseEntity<?> getProductLessThanQuantity(Long qty);

}
