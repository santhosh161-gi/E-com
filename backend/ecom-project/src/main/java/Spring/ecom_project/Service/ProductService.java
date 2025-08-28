package Spring.ecom_project.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import Spring.ecom_project.Repository.ProductRepository;
import Spring.ecom_project.entity.Product;

@Service
public class ProductService {
	@Autowired
	private ProductRepository repo;
	
	public List<Product> getProducts(){
		return repo.findAll();
	}
	public Product getProductId(int id) {
		return repo.findById(id).orElse(new Product());
	}
	public Product addProduct(Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getOriginalFilename());
		product.setImageType(imageFile.getContentType());
		product.setImageData(imageFile.getBytes());
		return repo.save(product);
	}
	public Product updateProduct(int id, Product product, MultipartFile imageFile) throws IOException {
		product.setImageName(imageFile.getName());
		product.setImageData(imageFile.getBytes());
		product.setImageType(imageFile.getContentType());
		return repo.save(product);
	}
	public void deleteProduct(int id) {
		repo.deleteById(id);
	}
	public List<Product> searchProduct(String keyword) {
		return repo.searchProducts(keyword);
	}
}
	
