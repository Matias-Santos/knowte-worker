package com.knowtes.worker.jobs.sqs;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("knowtes.aws.jobs")
public record SqsJobsProperties(String queueUrl) {
}
