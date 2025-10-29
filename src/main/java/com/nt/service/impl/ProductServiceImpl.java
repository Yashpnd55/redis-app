package com.nt.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.nt.entity.Product;
import com.nt.repository.IProductRepository;
import com.nt.service.IProductService;

@Service
public class ProductServiceImpl implements IProductService {
	
	@Autowired
	private IProductRepository prodRepo;

	@Override
	@CachePut(value="products", key="#result.pid")
	public Product addProduct(Product product) {
		Product saveProduct = this.prodRepo.save(product);
		return saveProduct;
	}

	@Override
	@Cacheable(value="products")
	public List<Product> showAllProducts() {		
		return this.prodRepo.findAll();
	}

	@Override
	@CacheEvict(value="products", allEntries=true)
	public String deleteProduct(Integer pid) {
		Optional<Product> opt = this.prodRepo.findById(pid);
		if(opt.isPresent()) {
			this.prodRepo.deleteById(pid);
			return "Product is found and deleted!!";
		}
		return "Product not found for deletion";
	}

	@Override
	@Cacheable(value="products", key="#a0")
	public Product findProductById(Integer pid) {
		return this.prodRepo.findById(pid).orElseThrow(() -> new IllegalArgumentException("Invalid pid"));
	}

}
