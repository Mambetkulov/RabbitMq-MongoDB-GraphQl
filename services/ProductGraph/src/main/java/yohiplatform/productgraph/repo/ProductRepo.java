package yohiplatform.productgraph.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import yohiplatform.productgraph.models.Product;

@Repository
public interface ProductRepo extends MongoRepository<Product, String> {

    Product findById(Integer id);
}
