package com.knowtes.worker.jobs.sqs;

import com.knowtes.worker.jobs.KnowteGenerationJob;
import com.knowtes.worker.knowte.KnowteGenerationService;
import com.knowtes.worker.knowte.dto.GenerateKnowteRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import software.amazon.awssdk.services.sqs.SqsClient;
import software.amazon.awssdk.services.sqs.model.DeleteMessageRequest;
import software.amazon.awssdk.services.sqs.model.ReceiveMessageRequest;
import tools.jackson.databind.json.JsonMapper;

@Component
@ConditionalOnProperty(name = "knowtes.jobs.provider", havingValue = "sqs")
public class SqsKnowteJobConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(SqsKnowteJobConsumer.class);

    private final SqsClient sqsClient;
    private final SqsJobsProperties properties;
    private final JsonMapper jsonMapper;
    private final KnowteGenerationService generationService;

    public SqsKnowteJobConsumer(
            SqsClient sqsClient,
            SqsJobsProperties properties,
            JsonMapper jsonMapper,
            KnowteGenerationService generationService
    ) {
        this.sqsClient = sqsClient;
        this.properties = properties;
        this.jsonMapper = jsonMapper;
        this.generationService = generationService;
    }

    @Scheduled(fixedDelayString = "${knowtes.aws.jobs.poll-delay}")
    public void receive() {
        var response = sqsClient.receiveMessage(ReceiveMessageRequest.builder()
                .queueUrl(properties.queueUrl())
                .maxNumberOfMessages(5)
                .waitTimeSeconds(10)
                .build());

        for (var message : response.messages()) {
            try {
                var job = jsonMapper.readValue(message.body(), KnowteGenerationJob.class);
                var result = generationService.generate(new GenerateKnowteRequest(job.sourceText(), job.knowtes()));
                LOGGER.info("Knowte job completed: jobId={}, resultType={}", job.jobId(), result.type());
                sqsClient.deleteMessage(DeleteMessageRequest.builder()
                        .queueUrl(properties.queueUrl())
                        .receiptHandle(message.receiptHandle())
                        .build());
            } catch (Exception exception) {
                LOGGER.error("Knowte job failed; SQS will make it available for retry: messageId={}",
                        message.messageId(), exception);
            }
        }
    }
}
