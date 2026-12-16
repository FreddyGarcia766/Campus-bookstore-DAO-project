package Controller;

import java.util.ArrayList;
import java.util.List;

import model.CreateProductRequest;

public class ProductValidator {
	
	public List<String> Validator(CreateProductRequest request){
		
		List<String> errorsMessages = new ArrayList<>();
		
		if(request == null) {
			errorsMessages.add("Request is NULL, TRY AGAIN");
			return errorsMessages;
		}
		
		if(request.getName() == null || request.getName().isBlank()) {
			errorsMessages.add("Request's name must not be null or blank, TRY AGAIN");
		}
		
		if(request.getPrice() == null || request.getPrice() <= 0.0) {
			errorsMessages.add("Request's price must not be null or must be greater than 0.0, TRY AGAIN");
		}
		
		if(request.getQuantity() < 0) {
			errorsMessages.add("Request's quantity must be greather than 0");
		}
		
		if(request.getSku() == null || request.getSku().isBlank()) {
			errorsMessages.add("SKU cannot be null or blank. TRY AGAIN!");
		}
		
		return errorsMessages;
	}
}
