package ai.runapi.ltxvideo;

import ai.runapi.core.BaseClient;
import ai.runapi.core.ClientOptions;
import ai.runapi.core.http.HttpTransport;
import java.net.URI;
import ai.runapi.ltxvideo.resources.AudioToVideoResource;
import ai.runapi.ltxvideo.resources.ImageToVideoResource;
import ai.runapi.ltxvideo.resources.TextToVideoResource;

/** LtxVideo model-family Java SDK client. */
public final class LtxVideoClient extends BaseClient {
  private final AudioToVideoResource audioToVideo;
  private final ImageToVideoResource imageToVideo;
  private final TextToVideoResource textToVideo;

  private LtxVideoClient(ClientOptions options) {
    super(options);
    this.audioToVideo = new AudioToVideoResource(transport(), options());
    this.imageToVideo = new ImageToVideoResource(transport(), options());
    this.textToVideo = new TextToVideoResource(transport(), options());
  }

  /** Creates a new LtxVideoClient builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Audio To Video operations. */
  public AudioToVideoResource audioToVideo() {
    return audioToVideo;
  }

  /** Image To Video operations. */
  public ImageToVideoResource imageToVideo() {
    return imageToVideo;
  }

  /** Text To Video operations. */
  public TextToVideoResource textToVideo() {
    return textToVideo;
  }

  /** Builder for {@link LtxVideoClient}. */
  public static final class Builder extends BaseClient.Builder<Builder> {
    private Builder() {}

    /** Sets the API key. If omitted, the SDK reads {@code RUNAPI_API_KEY}. */
    @Override
    public Builder apiKey(String value) {
      return super.apiKey(value);
    }

    /** Sets the RunAPI base URL. If omitted, the SDK reads {@code RUNAPI_BASE_URL}. */
    @Override
    public Builder baseUrl(String value) {
      return super.baseUrl(value);
    }

    /** Sets the RunAPI base URL from a URI. */
    @Override
    public Builder baseUrl(URI value) {
      return super.baseUrl(value);
    }

    /** Sets a custom HTTP transport. User-provided transports are not closed by SDK clients. */
    @Override
    public Builder transport(HttpTransport value) {
      return super.transport(value);
    }

    /** Builds an immutable LtxVideoClient. */
    @Override
    public LtxVideoClient build() {
      return new LtxVideoClient(options.build());
    }
  }
}
