package ai.runapi.ltxvideo.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for audio to video operations. */
public final class AudioToVideoModel extends LtxvideoValue {
  /** ltx-2.5-fast-audio-to-video model slug. */
  public static final AudioToVideoModel LTX_2_5_FAST_AUDIO_TO_VIDEO = new AudioToVideoModel("ltx-2.5-fast-audio-to-video");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public AudioToVideoModel(String value) {
    super(value);
  }
}
