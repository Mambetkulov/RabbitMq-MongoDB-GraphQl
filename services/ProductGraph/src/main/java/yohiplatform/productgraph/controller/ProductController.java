package yohiplatform.productgraph.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import yohiplatform.productgraph.models.Product;
import yohiplatform.productgraph.models.ProductInput;
import yohiplatform.productgraph.server.ProductServer;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ProductController {
    private final ProductServer productServer;

    @QueryMapping
    public Product getProductById(@Argument Integer id) {
        return productServer.getProduct(id);
    }

    @QueryMapping
    public List<Product> products() {
        return productServer.getProducts();
    }

    @MutationMapping
    public String createProduct(@Argument("product") ProductInput input) {
        return productServer.createProduct(input);
    }

    @MutationMapping
    public String updateProduct (@Argument Integer id,
                                 @Argument("product") ProductInput input) {
        return productServer.updateProduct(id, input);
    }

    @MutationMapping
    public String deleteProduct(@Argument Integer id) {
        return productServer.deleteProduct(id);
    }
}
