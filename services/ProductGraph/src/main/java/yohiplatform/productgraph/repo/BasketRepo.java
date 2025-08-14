package yohiplatform.productgraph.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import yohiplatform.productgraph.models.Basket;

@Repository
public interface BasketRepo extends MongoRepository<Basket, String> {

    Basket findById(Integer id);

    Basket findByUsername(String name);
}
