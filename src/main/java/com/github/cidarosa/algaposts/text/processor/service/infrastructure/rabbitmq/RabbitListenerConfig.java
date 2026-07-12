package com.github.cidarosa.algaposts.text.processor.service.infrastructure.rabbitmq;

import com.github.cidarosa.algaposts.text.processor.service.api.model.PostProcessingRequest;
import com.github.cidarosa.algaposts.text.processor.service.api.service.TextProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RabbitListenerConfig {

    private final TextProcessingService textProcessingService;

    @RabbitListener(queues = RabbitConfig.POST_QUEUE)
    public void consumeProcessing(@Payload PostProcessingRequest request) {
        textProcessingService.receivePost(request);
    }
}
