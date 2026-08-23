# Knowtes AWS deployment

This project uses AWS without coupling the core application to AWS SDK classes:

- Amazon SQS provides durable Knowte-generation jobs.
- AWS Lambda creates 512 px JPEG thumbnails when an image arrives in S3.
- Amazon S3 keeps original images under `uploads/` and generated files under `thumbnails/`.
- The bucket permits browser GET, HEAD, and PUT requests through signed URLs while remaining private.
- IAM roles and the AWS SDK default credential chain avoid credentials in source code.

Amazon Transcribe is intentionally not part of this deployment. The `AudioTranscriber`
port remains available for a different transcription provider.

## Local mode

The default configuration uses the placeholder transcriber and local job publisher:

```powershell
.\mvnw.cmd spring-boot:run
```

No AWS credentials are required in this mode.

## AWS mode

Build and deploy the infrastructure with AWS SAM:

```powershell
sam build
sam deploy --guided
```

Use the stack outputs to configure the Railway worker:

```text
KNOWTES_JOBS_PROVIDER=sqs
AWS_REGION=us-east-1
AWS_SQS_QUEUE_URL=<JobsQueueUrl stack output>
```

On Railway, use a narrowly scoped IAM access key that can only send, receive, and delete
messages on the generated queue. Do not commit access keys. In Lambda, AWS supplies
temporary role credentials automatically.

S3 is usage-priced and is not an indefinitely free service. Keep AWS Free Tier alerts
and a budget enabled, and review storage and request usage before the account leaves its
Free plan.
