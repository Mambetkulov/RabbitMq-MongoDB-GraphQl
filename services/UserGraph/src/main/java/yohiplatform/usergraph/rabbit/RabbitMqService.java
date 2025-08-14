package yohiplatform.usergraph.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import yohiplatform.usergraph.dto.UserDto;
import yohiplatform.usergraph.model.User;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitMqService {
    @Value("${rabbit.name}")
    private String queueName;

    private final RabbitTemplate rabbitTemplate;

    public void send ( UserDto userDto) {
        try{
            log.info(" message was send :{}", userDto.getType());
            rabbitTemplate.convertAndSend(queueName, userDto );
        }catch(Exception e){
            log.error( "something went wrong : >> {}", e.getMessage());
        }

    }

}
