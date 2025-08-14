package yohiplatform.productgraph.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import yohiplatform.productgraph.dto.UserDto;
import yohiplatform.productgraph.server.BasketService;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitMqConsummer {
    private final BasketService basketService;

    @RabbitListener(queues = {"first"})
    public void consume( UserDto userDto) {
        log.info("consume : {}" , userDto.getType());

      switch(userDto.getType()){
          case "CREATED" ->  basketService.createBasket(userDto.getUserName(), userDto.getUserId());
          case "UPDATED" ->  basketService.updateBasket(userDto.getUserName(), userDto.getUserId());
          case "DELETED" ->  basketService.deleteBasket(userDto.getUserId());
      }
    }
}
