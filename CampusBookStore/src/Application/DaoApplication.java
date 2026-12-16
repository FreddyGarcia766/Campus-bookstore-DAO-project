package Application;

import java.util.HashMap;

import model.CreateProductRequest;
import model.Product;
import dao.ProductDao;
import dao.ProductDaoImpl;
import service.ProductService;
import service.ProductServiceImpl;
import Controller.ProductController;

public class DaoApplication {
	
	public static void main(String[] args) {
		ProductDao dao = new ProductDaoImpl(new HashMap<String, Product>());
		
		ProductService service = new ProductServiceImpl(dao);
		ProductController controller = new ProductController(service);
		
		controller.handleCreate(new CreateProductRequest("QWERQWV", "IPhone 18", 1200.00, 10));
		controller.handleCreate(new CreateProductRequest("ADWDQQD", "Samsung Flip", 800.00, 15));
		controller.handleCreate(new CreateProductRequest("QWDQIDQ", "Pixel 11", 900.00, 5));
		System.out.println(controller.handleList());
		
		controller.handlePurchase("QWDQIDQ", 5);
		System.out.println(controller.handleList());
		
		controller.handelDelete("ADWDQQD");
		System.out.println(controller.handleList());
		
		System.out.println(controller.handelDelete("ADWDQQD"));
		System.out.println(controller.handleList());
		
		System.out.println();
		System.out.println(controller.handleGet("ADWDQQD"));
		
		controller.handleRestock("QWDQIDQ",20);
		System.out.println(controller.handleList());
		
		System.out.println(controller.handleCreate(new CreateProductRequest("QWDQIDQ", "Pixel 10", 600.00, 5)));
		System.out.println();
		System.out.println(controller.handleList());
		
		System.out.println(controller.handlePurchase("QWDQIDQ", 30));
		System.out.println();
		System.out.println(controller.handleList());
	}
}
