package yohiplatform.productgraph.models;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class ProductInput {
    private Integer id;
    private String name;
    private String mark;
    private String country;
    private Integer price;
}
