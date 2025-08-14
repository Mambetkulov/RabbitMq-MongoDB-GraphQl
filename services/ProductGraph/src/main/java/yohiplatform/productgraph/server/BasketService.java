package yohiplatform.productgraph.server;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import yohiplatform.productgraph.models.Basket;
import yohiplatform.productgraph.repo.BasketRepo;

@Service
@RequiredArgsConstructor
public class BasketService {
    private final BasketRepo basketRepo;



    public void createBasket(String userName, Integer id){
        Basket basket = new Basket();
        basket.setId(id);
        basket.setUsername(userName);
        basket.setCountOfProducts(0);
        basketRepo.save(basket);
    }

    public void updateBasket(String userName, Integer id){
        Basket basket = basketRepo.findById(id);
        basket.setUsername(userName);
        basketRepo.save(basket);
    }

    public void deleteBasket(Integer id){
        Basket basket = basketRepo.findById(id);
        basketRepo.delete(basket);
    }

    public Basket GetBasket(Integer id){
        return basketRepo.findById(id);
    }

    public Basket GetBasketByUserName(String userName){
        return basketRepo.findByUsername(userName);
    }


}
