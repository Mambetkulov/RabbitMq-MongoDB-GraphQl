package yohiplatform.productgraph.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "baskets")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Basket {
    private Integer id;
    private String username;
    private Integer countOfProducts;
}
