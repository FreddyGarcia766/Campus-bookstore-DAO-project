package Controller;

import java.util.List;
import model.CreateProductRequest;
import model.Product;
import service.ProductService;

public class ProductController {
	
	private ProductValidator validator = new ProductValidator();
	private ProductService service;
	
	public ProductController (ProductService service) {
		this.service = service;
	}
	
	public String handleCreate(CreateProductRequest request) {
		 List<String> possibleErrors = validator.Validator(request);
		 
		 if(!possibleErrors.isEmpty()) {
			 return "Invalid Request: " + String.join(" ", possibleErrors);
		 } 
		 
		 Product product = new Product(
				 request.getSku(),
				 request.getName(),
				 request.getPrice(),
				 request.getQuantity()
				 );
		 
		 try {
			 Product created = service.create(product);
			 return "Product was made successfully" + created;
			 
		 }catch(Exception e) {
			 
			 return "Failed to create a Product. " + e.getMessage();
		 }
	}
	
	public String handleGet(String sku) {
		if(sku == null || sku.isBlank()) {
			return "sku cannot be blank or null. TRY AGAIN";
		}
		
		try {
			Product product = service.getRequired(sku);
			return product.toString();
		}catch(Exception e) {
			return "Product could not be retrieved " + e.getMessage();
		}
	}
	
	public String handleList() {
		try {
			List<Product> list = service.list();
			
			if(list.isEmpty()) {
				return "No Product available";
			}
			
			StringBuilder products = new StringBuilder("Products\n");
			
			for(Product product : list) {
				products.append(product).append("\n");
;			}
			
			return products.toString();
			
		}catch(Exception e) {
			return "Error" + e.getMessage();
		}
	}
	
	public String handleRestock(String sku, int quantityToAdd) {
		if(sku == null || sku.isBlank()) {
			return "SKU cannot be null or blank";
		}
		
		if(quantityToAdd < 0) {
			return "Restock quantity cannot be less than 0";
		}
		
		try {
			Product restocked = service.restock(sku, quantityToAdd);
			
			return "Product has been restocked " + restocked;
		}catch(Exception e) {
			return "Restocked Error " + e.getMessage();
		}
		
	}
	
	public String handlePurchase(String sku, int quantityToBuy) {
		if(sku == null || sku.isBlank()) {
			return "SKU cannot be null or blank";
		}
		
		if(quantityToBuy <= 0) {
			return "Cannot buy 0 products";
		}
		
		try {
			Product updatedProduct = service.purchase(sku, quantityToBuy);
			return "Purchase successfull. Bought " + quantityToBuy + ". " + updatedProduct + " left";
			
		}catch(Exception e) {
			return "Purchase failed. " + e.getMessage();
		}
	}
	
	public String handelDelete(String sku) {
		if(sku == null || sku.isBlank()) {
			return "SKU cannot be null or blank";
		}
		
		try {
			service.delete(sku.trim());
			return "Product with sku: " + sku.trim() + " has been deleted";
		}catch(Exception e) {
			return "Product could not be deleted";
		}
	}
}
