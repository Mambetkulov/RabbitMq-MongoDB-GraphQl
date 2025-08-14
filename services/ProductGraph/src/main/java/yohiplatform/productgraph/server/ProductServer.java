package yohiplatform.productgraph.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import yohiplatform.productgraph.models.Product;
import yohiplatform.productgraph.models.ProductInput;
import yohiplatform.productgraph.repo.ProductRepo;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServer {
    private final ProductRepo repo;

    public String createProduct(ProductInput input) {
        Product product = new Product();
        product.setId(input.getId());
        return template(product,input,"product created");
    }

    public String updateProduct(Integer id,ProductInput input) {
       Product product = repo.findById(id);
       return template(product,input,"product updated");
    }


    public List<Product> getProducts() {
        return repo.findAll();
    }

    public Product getProduct(Integer id) {
        return repo.findById(id);
    }

    public String deleteProduct(Integer id) {
        Product product = repo.findById(id);
        try{
            repo.delete(product);
        }catch(Exception e){
            return "something went wrong";
        }
        return "product deleted";
    }


    private String template (Product product, ProductInput input, String result) {
        product.setName(input.getName());
        product.setMark(input.getMark());
        product.setPrice(input.getPrice());
        product.setCountry(input.getCountry());
        try{
            repo.save(product);
        }catch(Exception e){
            return e.getMessage();
        }
        return result;
    }




}
