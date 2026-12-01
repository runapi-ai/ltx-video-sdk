package ai.runapi.ltxvideo.types;

import com.fasterxml.jackson.annotation.JsonCreator;

/** Model slug for image to video operations. */
public final class ImageToVideoModel extends LtxvideoValue {
  /** ltx-2.5-fast-image-to-video model slug. */
  public static final ImageToVideoModel LTX_2_5_FAST_IMAGE_TO_VIDEO = new ImageToVideoModel("ltx-2.5-fast-image-to-video");
  /** ltx-2.5-pro-image-to-video model slug. */
  public static final ImageToVideoModel LTX_2_5_PRO_IMAGE_TO_VIDEO = new ImageToVideoModel("ltx-2.5-pro-image-to-video");

  /** Creates a model value from a literal model slug. */
  @JsonCreator
  public ImageToVideoModel(String value) {
    super(value);
  }
}
