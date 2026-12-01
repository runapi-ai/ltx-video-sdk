# LTX Video Java SDK for RunAPI

[![Maven Central](https://img.shields.io/maven-central/v/ai.runapi/runapi-ltx-video)](https://central.sonatype.com/artifact/ai.runapi/runapi-ltx-video)

The LTX Video Java SDK provides typed text-to-video, image-to-video, and audio-to-video clients. Audio-to-video accepts a fractional `durationSeconds`; omit it to follow the source audio within the model limit.

## Requirements

The SDK targets Java 8 bytecode and is tested on Java 8, 11, 17, and 21.

## Install

```kotlin
dependencies {
  implementation("ai.runapi:runapi-ltx-video:0.1.0")
}
```

```xml
<dependency>
  <groupId>ai.runapi</groupId>
  <artifactId>runapi-ltx-video</artifactId>
  <version>0.1.0</version>
</dependency>
```

## Quick start

```java
import ai.runapi.ltxvideo.LtxVideoClient;
import ai.runapi.ltxvideo.types.CompletedTextToVideoResponse;
import ai.runapi.ltxvideo.types.TextToVideoModel;
import ai.runapi.ltxvideo.types.TextToVideoParams;

LtxVideoClient client = LtxVideoClient.builder()
    .apiKey(System.getenv("RUNAPI_API_KEY"))
    .build();

CompletedTextToVideoResponse result = client.textToVideo().run(
    TextToVideoParams.builder()
        .model(TextToVideoModel.LTX_2_5_FAST_TEXT_TO_VIDEO)
        .prompt("A slow tracking shot across sunlit cedar trees")
        .build()
);
```

Use `create` to submit, `get` to fetch task status, and `run` to create and poll until completion. Keep `RUNAPI_API_KEY` in the environment or a secret manager.

RunAPI-generated file URLs are temporary. Store generated files in durable storage within 7 days.

## Links

- Model overview: https://runapi.ai/models/ltx-video
- Fast Text to Video: https://runapi.ai/models/ltx-video/ltx-2.5-fast-text-to-video
- Fast Image to Video: https://runapi.ai/models/ltx-video/ltx-2.5-fast-image-to-video
- Fast Audio to Video: https://runapi.ai/models/ltx-video/ltx-2.5-fast-audio-to-video
- Pro Text to Video: https://runapi.ai/models/ltx-video/ltx-2.5-pro-text-to-video
- Pro Image to Video: https://runapi.ai/models/ltx-video/ltx-2.5-pro-image-to-video
- API reference: https://runapi.ai/docs/api/ltx-video/text-to-video
- SDK docs: https://runapi.ai/docs/resources/sdks
- Repository: https://github.com/runapi-ai/ltx-video-sdk

## License

Licensed under the Apache License, Version 2.0.
