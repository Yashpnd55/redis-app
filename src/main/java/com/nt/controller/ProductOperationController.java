package com.nt.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nt.entity.Product;
import com.nt.service.IProductService;

@RestController
@RequestMapping("/product-api")
public class ProductOperationController {
	
	@Autowired
	private IProductService prodService;
	
	@PostMapping("/save")
	public ResponseEntity<String> saveProduct(@RequestBody Product prod){
		Product savedProduct = this.prodService.addProduct(prod);
		return new ResponseEntity<String>(savedProduct.toString() + " is saved!!", HttpStatus.CREATED);
	}
	
	@GetMapping("/find/{pid}")
	public ResponseEntity<Product> findProductById(@PathVariable("pid") Integer pid) {
		Product prod = this.prodService.findProductById(pid);
		return new ResponseEntity<Product>(prod, HttpStatus.OK);
	}
	
	@GetMapping("/report")
	public ResponseEntity<List<Product>> showAllProducts() {
		List<Product> products = this.prodService.showAllProducts();
		return new ResponseEntity<List<Product>>(products, HttpStatus.OK);
	}
	
	@DeleteMapping("/delete/{pid}")
	public ResponseEntity<String> deleteProductById(@PathVariable("pid") int pid) {
		String msg = this.prodService.deleteProduct(pid);
		return new ResponseEntity<String>(msg, HttpStatus.OK);
	}

}
