package ai.runapi.ltxvideo.types;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Parameters for text to video operations. */
public final class TextToVideoParams {
  private final String model;
  private final String prompt;
  private final String outputResolution;
  private final Integer durationSeconds;
  private final Integer fps;
  private final Integer seed;
  private final String callbackUrl;
  private final String aspectRatio;

  private TextToVideoParams(Builder builder) {
    this.model = builder.model;
    this.prompt = builder.prompt;
    this.outputResolution = builder.outputResolution;
    this.durationSeconds = builder.durationSeconds;
    this.fps = builder.fps;
    this.seed = builder.seed;
    this.callbackUrl = builder.callbackUrl;
    this.aspectRatio = builder.aspectRatio;
  }

  /** Creates a new TextToVideoParams builder. */
  public static Builder builder() {
    return new Builder();
  }

  /** Returns the RunAPI action key for this request. */
  public String action() {
    return "ltx-video/text-to-video";
  }

  /** Converts these parameters to the JSON request body shape. */
  public Map<String, Object> toMap() {
    Map<String, Object> raw = new LinkedHashMap<String, Object>();
    raw.put("model", LtxvideoParamUtils.wireValue(model));
    raw.put("prompt", LtxvideoParamUtils.wireValue(prompt));
    raw.put("output_resolution", LtxvideoParamUtils.wireValue(outputResolution));
    raw.put("duration_seconds", LtxvideoParamUtils.wireValue(durationSeconds));
    raw.put("fps", LtxvideoParamUtils.wireValue(fps));
    raw.put("seed", LtxvideoParamUtils.wireValue(seed));
    raw.put("callback_url", LtxvideoParamUtils.wireValue(callbackUrl));
    raw.put("aspect_ratio", LtxvideoParamUtils.wireValue(aspectRatio));
    return LtxvideoParamUtils.compact(raw);
  }



  /** Builder for {@link TextToVideoParams}. */
  public static final class Builder {
    private String model;
    private String prompt;
    private String outputResolution;
    private Integer durationSeconds;
    private Integer fps;
    private Integer seed;
    private String callbackUrl;
    private String aspectRatio;

    private Builder() {}

    /** Sets the model slug using a typed model value. */
    public Builder model(TextToVideoModel value) {
      this.model = java.util.Objects.requireNonNull(value, "model").value();
      return this;
    }

    /** Sets the model slug using a string value. */
    public Builder model(String value) {
      this.model = value;
      return this;
    }


    /** Sets the text prompt. */
    public Builder prompt(String value) {
      this.prompt = value;
      return this;
    }

    /** Sets the output resolution. */
    public Builder outputResolution(String value) {
      this.outputResolution = value;
      return this;
    }

    /** Sets the duration in seconds. */
    public Builder durationSeconds(int value) {
      this.durationSeconds = value;
      return this;
    }

    /** Sets the FPS. */
    public Builder fps(int value) {
      this.fps = value;
      return this;
    }

    /** Sets the random seed. */
    public Builder seed(int value) {
      this.seed = value;
      return this;
    }

    /** Sets the webhook URL for task completion notifications. */
    public Builder callbackUrl(String value) {
      this.callbackUrl = value;
      return this;
    }

    /** Sets the output aspect ratio. */
    public Builder aspectRatio(String value) {
      this.aspectRatio = value;
      return this;
    }

    /** Builds immutable text to video parameters. */
    public TextToVideoParams build() {
      return new TextToVideoParams(this);
    }
  }
}
