package service;

import java.util.List;
import model.Product;
import dao.ProductDao;

public class ProductServiceImpl implements ProductService{
	
	public ProductDao productDao;
	
	public ProductServiceImpl(ProductDao productDao) {
		this.productDao = productDao;
	}
	
	@Override
	public Product create(Product product) {
		if(product.getName() == null || product.getName().isBlank() ||
				product.getSku() == null || product.getSku().isBlank()) {
			throw new IllegalArgumentException("SKU cannot be null or blank");
		}
		
		if(product.getPrice() == null || product.getPrice() <= 0.0) {
			throw new IllegalArgumentException(
					"Price must not be null and must be greater than 0");
		}
		
		if(product.getQuantity() < 0 ) {
			throw new IllegalArgumentException("Product quantity must be 0 or greater");
		}
		
		if(productDao.findBySku(product.getSku()).isPresent()) {
			throw new IllegalArgumentException("product already exists ");
		}
		
		return productDao.save(product);
	}

	@Override
	public Product getRequired(String sku) {
		return productDao.findBySku(sku).orElseThrow(() -> new IllegalArgumentException());
	}

	@Override
	public List<Product> list() {
		return productDao.findAll();
	}

	@Override
	public Product restock(String sku, int quantityToAdd) {
		if(quantityToAdd <= 0) {
			throw new IllegalArgumentException("Can't restock");
		}
		
		Product value = getRequired(sku);
		
		value.setQuanitiy(value.getQuantity() + quantityToAdd);
		
		return productDao.save(value);
	}

	@Override
	public Product purchase(String sku, int quantityToBuy) {
		if(quantityToBuy <= 0) {
			throw new IllegalArgumentException("Can't purchase less than 0 items");
		}
		
		Product value = getRequired(sku);
		
		if(value.getQuantity() < quantityToBuy) {
			throw new IllegalArgumentException("Not enough in stock");
		}
		
		value.setQuanitiy(value.getQuantity() - quantityToBuy);
		
		return productDao.save(value);
	}

	@Override
	public boolean delete(String sku) {
		return productDao.deleteBySku(sku);
	}

}
