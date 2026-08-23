package com.knowtes.worker.jobs.sqs;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.sqs.SqsClient;

@Configuration(proxyBeanMethods = false)
@EnableConfigurationProperties(SqsJobsProperties.class)
@EnableScheduling
@ConditionalOnProperty(name = "knowtes.jobs.provider", havingValue = "sqs")
public class SqsJobsConfiguration {

    @Bean
    SqsClient sqsClient(@Value("${knowtes.aws.region}") String region) {
        return SqsClient.builder().region(Region.of(region)).build();
    }
}
