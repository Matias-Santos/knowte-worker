package com.knowtes.worker.image.lambda;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;
import com.amazonaws.services.lambda.runtime.events.S3Event;
import com.knowtes.worker.image.ImageThumbnailer;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

public class S3ImageThumbnailHandler implements RequestHandler<S3Event, Void> {

    private static final String UPLOAD_PREFIX = "uploads/";
    private static final String THUMBNAIL_PREFIX = "thumbnails/";
    private static final int MAXIMUM_SOURCE_BYTES = 10 * 1024 * 1024;
    private static final int THUMBNAIL_DIMENSION = 512;

    private final S3Client s3Client;

    public S3ImageThumbnailHandler() {
        this(S3Client.create());
    }

    S3ImageThumbnailHandler(S3Client s3Client) {
        this.s3Client = s3Client;
    }

    @Override
    public Void handleRequest(S3Event event, Context context) {
        for (var record : event.getRecords()) {
            var bucket = record.getS3().getBucket().getName();
            var key = record.getS3().getObject().getUrlDecodedKey();
            if (!key.startsWith(UPLOAD_PREFIX)) {
                context.getLogger().log("Skipping object outside uploads/: " + key);
                continue;
            }
            if (record.getS3().getObject().getSizeAsLong() > MAXIMUM_SOURCE_BYTES) {
                throw new IllegalArgumentException("Image exceeds the 10 MB processing limit: " + key);
            }

            var source = s3Client.getObjectAsBytes(GetObjectRequest.builder()
                    .bucket(bucket)
                    .key(key)
                    .build()).asByteArray();
            var thumbnail = ImageThumbnailer.createJpeg(source, THUMBNAIL_DIMENSION);
            var outputKey = THUMBNAIL_PREFIX + key.substring(UPLOAD_PREFIX.length()) + ".jpg";

            s3Client.putObject(PutObjectRequest.builder()
                            .bucket(bucket)
                            .key(outputKey)
                            .contentType("image/jpeg")
                            .cacheControl("public, max-age=31536000, immutable")
                            .build(),
                    RequestBody.fromBytes(thumbnail));
            context.getLogger().log("Created thumbnail: s3://" + bucket + "/" + outputKey);
        }
        return null;
    }
}
