package com.nt.service;

import java.util.List;

import com.nt.entity.Product;

public interface IProductService {
	
	public Product addProduct(Product product);
	public List<Product> showAllProducts();
	public String deleteProduct(Integer pid);
	public Product findProductById(Integer pid);

}
