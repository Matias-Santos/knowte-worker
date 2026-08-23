package com.knowtes.worker.jobs;

public interface KnowteJobPublisher {

    void publish(KnowteGenerationJob job);
}
