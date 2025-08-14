package yohiplatform.productgraph.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import yohiplatform.productgraph.models.Basket;
import yohiplatform.productgraph.server.BasketService;

@Controller
@RequiredArgsConstructor
public class BasketController {
    private final BasketService basketService;


    @QueryMapping
    public Basket getBasketById(@Argument Integer id) {
        return basketService.GetBasket(id);
    }

    @QueryMapping
    public Basket getBasketByUsername(@Argument String username) {
        return basketService.GetBasketByUserName(username);
    }
}
