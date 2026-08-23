package com.knowtes.worker.jobs.sqs;

import com.knowtes.worker.jobs.KnowteGenerationJob;
import com.knowtes.worker.jobs.KnowteJobPublisher;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.SendMessageRequest;
import tools.jackson.databind.json.JsonMapper;

@Component
@ConditionalOnProperty(name = "knowtes.jobs.provider", havingValue = "sqs")
public class SqsKnowteJobPublisher implements KnowteJobPublisher {

    private final SqsClient sqsClient;
    private final SqsJobsProperties properties;
    private final JsonMapper jsonMapper;

    public SqsKnowteJobPublisher(SqsClient sqsClient, SqsJobsProperties properties, JsonMapper jsonMapper) {
        this.sqsClient = sqsClient;
        this.properties = properties;
        this.jsonMapper = jsonMapper;
        if (properties.queueUrl() == null || properties.queueUrl().isBlank()) {
            throw new IllegalStateException("AWS_SQS_QUEUE_URL is required when the jobs provider is sqs.");
        }
    }

    @Override
    public void publish(KnowteGenerationJob job) {
        sqsClient.sendMessage(SendMessageRequest.builder()
                .queueUrl(properties.queueUrl())
                .messageBody(jsonMapper.writeValueAsString(job))
                .build());
    }
}
