package com.knowtes.worker.jobs.local;

import com.knowtes.worker.jobs.KnowteGenerationJob;
import com.knowtes.worker.jobs.KnowteJobPublisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@ConditionalOnProperty(name = "knowtes.jobs.provider", havingValue = "local", matchIfMissing = true)
public class LocalKnowteJobPublisher implements KnowteJobPublisher {

    private static final Logger LOGGER = LoggerFactory.getLogger(LocalKnowteJobPublisher.class);

    @Override
    public void publish(KnowteGenerationJob job) {
        LOGGER.info("Local Knowte job accepted: jobId={}", job.jobId());
    }
}
