package com.knowtes.worker.transcription;

public interface AudioTranscriber {

    TranscriptionResult transcribe(TranscriptionRequest request);
}
