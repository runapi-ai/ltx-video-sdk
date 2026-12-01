package ai.runapi.ltxvideo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ai.runapi.core.http.HttpRequest;
import ai.runapi.core.http.HttpResponse;
import ai.runapi.core.http.HttpTransport;
import ai.runapi.core.http.JsonRequestBody;
import ai.runapi.core.json.Json;
import ai.runapi.ltxvideo.types.AudioToVideoModel;
import ai.runapi.ltxvideo.types.AudioToVideoParams;
import ai.runapi.ltxvideo.types.AudioToVideoResponse;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import org.junit.jupiter.api.Test;

class LtxVideoAudioTest {
  @Test
  void preservesFractionalDurationAndOptionalFrameUrls() throws Exception {
    CapturingTransport transport = new CapturingTransport();
    LtxVideoClient client = LtxVideoClient.builder().apiKey("test").transport(transport).build();
    client.audioToVideo().create(AudioToVideoParams.builder()
        .model(AudioToVideoModel.LTX_2_5_FAST_AUDIO_TO_VIDEO)
        .prompt("A natural speaking portrait")
        .sourceAudioUrl("https://cdn.runapi.ai/public/samples/voice.mp3")
        .durationSeconds(2.01)
        .build());

    ByteArrayOutputStream body = new ByteArrayOutputStream();
    ((JsonRequestBody) transport.request.getBody()).writeTo(body);
    assertEquals(2.01, Json.mapper().readTree(body.toByteArray()).get("duration_seconds").asDouble());
    assertEquals("/api/v1/ltx_video/audio_to_video", transport.request.getPath());

    AudioToVideoResponse result = client.audioToVideo().get("task_1");
    assertEquals("/api/v1/ltx_video/audio_to_video/task_1", transport.request.getPath());
    assertEquals("https://file.runapi.ai/first.jpg", result.getFirstFrameImageUrl());
    assertEquals("https://file.runapi.ai/last.jpg", result.getLastFrameImageUrl());
  }

  private static final class CapturingTransport implements HttpTransport {
    private HttpRequest request;

    public HttpResponse send(HttpRequest request) {
      this.request = request;
      return new HttpResponse(200,
          "{\"id\":\"task_1\",\"status\":\"completed\",\"videos\":[{\"url\":\"https://file.runapi.ai/result.mp4\"}],\"first_frame_image_url\":\"https://file.runapi.ai/first.jpg\",\"last_frame_image_url\":\"https://file.runapi.ai/last.jpg\"}",
          Collections.emptyMap());
    }

    public void close() {}
  }
}
