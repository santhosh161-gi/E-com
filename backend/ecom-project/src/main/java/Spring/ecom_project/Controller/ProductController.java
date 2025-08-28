package Spring.ecom_project.Controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
//import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
///import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import Spring.ecom_project.Service.ProductService;
import Spring.ecom_project.entity.Product;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class ProductController {
	@Autowired
    private ProductService service;
	

	@GetMapping("/products")
	public List<Product> getProducts(){
		return service.getProducts();
	}
	@GetMapping("/product/{id}")
	public Product getProduct(@PathVariable int id) {
		return service.getProductId(id);
	}
	@PostMapping("/product")
	public ResponseEntity<?> addProduct(@RequestPart Product product,@RequestPart MultipartFile imageFile){
		try {
			Product pro=service.addProduct(product,imageFile);
			return new ResponseEntity<>(pro,HttpStatus.CREATED);
		} catch (Exception e) {
		
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	@GetMapping("/product/{id}/image")
	public ResponseEntity<byte[]> getImageById(@PathVariable int id){
		Product pro=service.getProductId(id);
		byte[] imageFile=pro.getImageData();
		
		return ResponseEntity.ok()
				.contentType(MediaType.valueOf(pro.getImageType()))
				.body(imageFile);
		
	}

	@PutMapping("/product/{id}")
	public ResponseEntity<String> updateProduct(@PathVariable int id,@RequestPart Product product,@RequestPart MultipartFile imageFile){
		Product product1 = null;
		try {
			product1 = service.updateProduct(id,product,imageFile);
		} catch (IOException e) {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		if(product1 != null) {
			return new ResponseEntity<>(HttpStatus.OK);
		}
		else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		

}
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable int id){
		Product product2=service.getProductId(id);
		if(product2 != null) {
			service.deleteProduct(id);
			return new ResponseEntity<>(HttpStatus.OK);
		}else {
			return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
		}
		
	}
	@GetMapping("/products/search")
	public ResponseEntity<List<Product>> searchProduct(@RequestParam String keyword){
		List<Product> products=service.searchProduct(keyword);
		return new ResponseEntity<>(products,HttpStatus.OK);
		
	}
	}
