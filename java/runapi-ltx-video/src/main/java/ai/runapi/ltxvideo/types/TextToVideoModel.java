package ai.runapi.ltxvideo.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for text to video operations. */
public final class TextToVideoModel extends LtxvideoValue {
  /** ltx-2.5-fast-text-to-video model slug. */
  public static final TextToVideoModel LTX_2_5_FAST_TEXT_TO_VIDEO = new TextToVideoModel("ltx-2.5-fast-text-to-video");
  /** ltx-2.5-pro-text-to-video model slug. */
  public static final TextToVideoModel LTX_2_5_PRO_TEXT_TO_VIDEO = new TextToVideoModel("ltx-2.5-pro-text-to-video");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public TextToVideoModel(String value) {
    super(value);
  }
}
