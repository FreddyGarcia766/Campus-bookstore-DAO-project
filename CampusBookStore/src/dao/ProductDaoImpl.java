package dao;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

import model.Product;

public class ProductDaoImpl implements ProductDao{
	
	private Map<String, Product> productList;
	
	public ProductDaoImpl(Map<String, Product> productList) {
		this.productList = productList;
	} 
	
	@Override
	public Product save(Product product) {
		Product value = Objects.requireNonNull(product, "product");
		
		productList.put(value.getSku(), value);
		
		return productList.get(value.getSku());
	}

	@Override
	public Optional<Product> findBySku(String sku) {
		return Optional.ofNullable(productList.get(sku));
	}

	@Override
	public List<Product> findAll() {
		return List.copyOf(productList.values());
	}

	@Override
	public boolean deleteBySku(String sku) {
		return productList.remove(sku) != null;
	}
	
}
		
