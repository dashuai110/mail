package com.citc.reporting.consumer;

import com.citc.reporting.dao.entity.SwaggerReport;
import com.citc.reporting.service.SwaggerService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.MessageHeaders;
import org.springframework.messaging.handler.annotation.Headers;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.annotation.Resource;
import java.util.Optional;

@Component
public class KafkaCoumserSwagger {
    private static final Logger LOG = LoggerFactory.getLogger(KafkaCoumserSwagger.class);
    @Resource
    SwaggerService swaggerService;
    @Resource
    private ObjectMapper objectMapper;
    @KafkaListener(topics = "ms-backend-swagger")
    public void listen(ConsumerRecord<?, String> record ) throws JsonProcessingException {

        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            SwaggerReport swaggerReport = objectMapper.readValue(record.value(), SwaggerReport.class);
            swaggerService.insert(swaggerReport);
        }
    }
//    @KafkaListener(topics="ms-backend-swagger")
//    public void receive(@Payload String message, @Headers MessageHeaders headers){
//        LOG.info("KafkaMessageConsumer 接收到消息："+message);
//
//        headers.keySet().forEach(key->LOG.info("{}: {}",key,headers.get(key)));
//    }
}
