package com.ey.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ey.dto.request.AddProductRequest;
import com.ey.dto.request.AddStockRequest;
import com.ey.dto.request.DispatchStockRequest;
import com.ey.dto.request.ProductUpdateRequest;
import com.ey.dto.response.ProductResponse;
import com.ey.mapper.ProductMapper;
import com.ey.model.Product;
import com.ey.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService{
	@Autowired
	private  ProductRepository prodRepo;

	@Override
	public ResponseEntity<?> addProduct(AddProductRequest request) {
		//copy contents from request object to entity object
		Product product = ProductMapper.AddProductToProduct(request);
				
				//save it in table ad get saved object
				Product savedProduct = prodRepo.save(product);
				
				//copy contents from saved objects to resposnse object and return
				ProductResponse response=ProductMapper.ProductToResponse(savedProduct);
				return  new ResponseEntity<>(response,HttpStatus.CREATED);
	}

	@Override
	public ResponseEntity<?> addStock(AddStockRequest request) {
		Product product = prodRepo.findById(request.getId()).orElseThrow(()->new RuntimeException("product not found"));
		
		product.setQuantity(product.getQuantity()+request.getQuantity());
		Product savedProduct = prodRepo.save(product);
		ProductResponse response = ProductMapper.ProductToResponse(savedProduct);
		return new ResponseEntity<>(response,HttpStatus.OK);

	}

	@Override
	public ResponseEntity<?> dispatchStock(DispatchStockRequest request) {
Product product = prodRepo.findById(request.getId()).orElseThrow(()->new RuntimeException("product not found"));
		if(product.getQuantity()<request.getQuantity())
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("insufficient product quantity");
		}
		product.setQuantity(product.getQuantity()-request.getQuantity());
		Product savedProduct = prodRepo.save(product);
		ProductResponse response = ProductMapper.ProductToResponse(savedProduct);
		return new ResponseEntity<>(response,HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> getAllproducts() {
		List<Product> products =prodRepo.findAll();
		if(products.isEmpty())
			return  ResponseEntity
					.ok("no products added");
		
		// copy list of entities to list of student response objects
		List<ProductResponse> pList=new ArrayList<>();
		for(Product prod:products)
			pList.add(ProductMapper.ProductToResponse(prod));
		
		//return list of responses
		return ResponseEntity
				.ok(pList);
	}

	@Override
	public ResponseEntity<?> getProductById(int id) {
		Optional< Product> product = prodRepo.findById( id);
	    if (product.isEmpty()) {
	        return new ResponseEntity<>(
	                "product not found with id: " + id,
	                HttpStatus.NOT_FOUND);
	    }
	    ProductResponse response =
	            ProductMapper.ProductToResponse(product.get());
	    return new ResponseEntity<>(
	            response,
	            HttpStatus.OK);	
	    }

	@Override
	public ResponseEntity<?> deleteProduct(int id) {
		Optional< Product> product = prodRepo.findById( id);
	    if (product.isEmpty()) {
	        return new ResponseEntity<>(
	                "Productt not found with id: " + id,
	                HttpStatus.NOT_FOUND);
	    }
	    prodRepo.deleteById( id);
	    return new ResponseEntity<>(
	            "Product deleted successfully",
	            HttpStatus.OK);
	}

	@Override
	public ResponseEntity<?> updateProduct(ProductUpdateRequest request) {

		if (prodRepo.findById(request.getId()).isEmpty())

			return new ResponseEntity<>("This Product ID does not exist", HttpStatus. NOT_FOUND);

		Product product = prodRepo. getById(request.getId());

		product.setProductType(request.getProductType());

		product.setBrand(request.getBrand());

		product. setModel(request.getModel());

		product.setPrice(request.getPrice());

		Product savedProduct = prodRepo.save(product);

		ProductResponse response = ProductMapper.ProductToResponse(savedProduct);

	   return new ResponseEntity<>(response, HttpStatus.OK);

	}
 
	@Override

	public ResponseEntity<?> getLessQuantity(int quantity) {

		List<Product> pro = prodRepo.findByQuantityLessThan(quantity);

		if(pro.isEmpty())

			return ResponseEntity

					.status(HttpStatus.OK)

					.body("No Students Registered");

		return ResponseEntity.ok(pro);

	}
 

	
	}
	
	



