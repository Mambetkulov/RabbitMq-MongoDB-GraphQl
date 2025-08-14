package yohiplatform.usergraph.config;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.ApplicationListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class QueueInitializer implements ApplicationListener<ApplicationReadyEvent> {
    private final RabbitAdmin rabbitAdmin;
    private final Queue queue;

    @Override
    public void onApplicationEvent(ApplicationReadyEvent event) {
        rabbitAdmin.declareQueue(queue);
    }
}
