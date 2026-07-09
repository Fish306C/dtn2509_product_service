package org.example.dtn2509productservice.consumer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.dtn2509productservice.consumer.dto.OrderCreatedEvent;
import org.example.dtn2509productservice.dto.request.LockProductItemRequest;
import org.example.dtn2509productservice.dto.request.LockProductRequest;
import org.example.dtn2509productservice.service.impl.ProductService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderCreatedConsumer {
    private final ProductService productService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @RetryableTopic(
            attempts = "4",
            backoff = @Backoff(delay = 2000, multiplier = 2)
    )
    @KafkaListener(topics = "order_created")
    public void handleOrderCratedEvent(String orderString) throws JsonProcessingException {
        OrderCreatedEvent orderCreatedEvent = objectMapper.readValue(orderString, OrderCreatedEvent.class);
        log.info("Receive order message {}", orderCreatedEvent);

        if (orderCreatedEvent == null) {
            throw new RuntimeException("Mock exception");
        }
        List<LockProductItemRequest> lockProductItems = new ArrayList<>();

        orderCreatedEvent.getOrderItems().forEach(orderItem -> {
            LockProductItemRequest lockProductItem = new LockProductItemRequest();
            lockProductItem.setProductId(orderItem.getProductId());
            lockProductItem.setQuantity(orderItem.getQuantity());

            lockProductItems.add(lockProductItem);
        });

        LockProductRequest lockProductReq = new LockProductRequest();
        lockProductReq.setItems(lockProductItems);

        productService.lockProducts(lockProductReq);
        log.info("Success to lock product item of {}", orderCreatedEvent.getId());
    }
}