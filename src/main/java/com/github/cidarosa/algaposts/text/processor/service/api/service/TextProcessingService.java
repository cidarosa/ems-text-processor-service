package com.github.cidarosa.algaposts.text.processor.service.api.service;

import com.github.cidarosa.algaposts.text.processor.service.infrastructure.rabbitmq.RabbitConfig;
import com.github.cidarosa.algaposts.text.processor.service.api.model.PostProcessingRequest;
import com.github.cidarosa.algaposts.text.processor.service.api.model.PostProcessingResult;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class TextProcessingService {

    private final AmqpTemplate amqpTemplate;

    public TextProcessingService(AmqpTemplate amqpTemplate) {
        this.amqpTemplate = amqpTemplate;
    }

    public void receivePost(PostProcessingRequest request) {

        int words = countWord(request.getPostBody());

        BigDecimal value = new BigDecimal(words * 0.10);

        PostProcessingResult result = new PostProcessingResult(
                request.getPostId(),
                words,
                value
        );

        amqpTemplate.convertAndSend(RabbitConfig.RESULT_QUEUE, result);

    }

    private int countWord(String postBody) {

        String[] words = postBody.trim().split("\\s+");

        return words.length;

    }
}
