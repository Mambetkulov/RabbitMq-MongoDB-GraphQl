package yohiplatform.usergraph.repo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import yohiplatform.usergraph.model.User;

@Repository
public interface UserRepo extends MongoRepository<User, String> {

    User findById(Integer id);
}
