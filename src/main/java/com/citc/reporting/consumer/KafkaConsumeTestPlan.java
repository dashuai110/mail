package com.citc.reporting.consumer;


import com.citc.reporting.service.SwaggerService;
import com.citc.reporting.service.TestPlanExecuteService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;
import java.util.Optional;

/**
 * @author shahaiinfo666
 */
@Component
public class KafkaConsumeTestPlan {

    @Resource
    TestPlanExecuteService testPlanExecuteService;

    @KafkaListener(topics = "ms-backend-testPlan")
    public void listen(ConsumerRecord<?, String> record ) {
        Optional<?> kafkaMessage = Optional.ofNullable(record.value());
        if (kafkaMessage.isPresent()) {
            String value = record.value();
            testPlanExecuteService.saveResult(value);
//            testPlanExecuteService.saveDynamicAgile(value);
        }
    }

}
