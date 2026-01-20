package com.ey.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ey.dto.request.AddProductRequest;
import com.ey.dto.request.AddStockRequest;
import com.ey.dto.request.DispatchStockRequest;
import com.ey.dto.request.ProductUpdateRequest;
import com.ey.service.ProductService;

@RestController
@RequestMapping("/produ")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	@PostMapping
	public ResponseEntity<?> addproducts( @RequestBody  AddProductRequest request) {
		return productService.addProduct(request);
	}

	@PutMapping("/addStock")
	public ResponseEntity<?> addStock( @RequestBody  AddStockRequest request) {
		return productService.addStock(request);
	}
	@PutMapping("/dispatchStock")
	public ResponseEntity<?> diapatchStock( @RequestBody  DispatchStockRequest request) {
		return productService.dispatchStock(request);
	}
	@GetMapping
	public ResponseEntity<?> getAllProducts(){
		return productService.getAllproducts();
	}
	@GetMapping("/{id}")
	public ResponseEntity<?> getProductById(@PathVariable int id){

		return productService.getProductById(id);
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteProduct(@PathVariable int id){

		return productService.deleteProduct(id);
	}
	
	@PutMapping("/update")

	public ResponseEntity<?> updateProduct(@RequestBody ProductUpdateRequest request){

		return productService.updateProduct(request);

	}

	
 
	}

	
