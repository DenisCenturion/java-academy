package com.java.academy.unidad1;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.java.academy.unidad0.Product;

public class ProductCatalog {

	private final Map<String, Product> productos = new HashMap<>();

	public void addProduct(Product product) {

		Product anterior = productos.putIfAbsent(product.getSku(), product);

		if (anterior != null) {
			throw new IllegalArgumentException("El producto ya existe");
		}

	}
	
	public Product findBySku(String sku) {
		return productos.get(sku);
	}
	
	public int count() {
		return productos.size();
	}
	
	public Collection<Product> findAll() {
	    return List.copyOf(productos.values());
	}

}