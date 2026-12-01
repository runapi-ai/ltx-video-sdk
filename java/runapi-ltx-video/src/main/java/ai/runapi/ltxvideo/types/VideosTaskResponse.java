package ai.runapi.ltxvideo.types;

import ai.runapi.core.errors.ValidationException;
import ai.runapi.core.polling.AbstractTaskResponse;
import ai.runapi.core.polling.Poller;
import ai.runapi.core.polling.TaskStatus;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;

/** Task response base containing generated video results. */
public class VideosTaskResponse extends AbstractTaskResponse implements Poller.CompletedResult {
  @JsonProperty("id")
  private String id;

  @JsonProperty("status")
  private String status;

  @JsonProperty("error")
  private String error;

  @JsonProperty("videos")
  private List<Video> videos;

  @JsonProperty("first_frame_image_url")
  private String firstFrameImageUrl;

  @JsonProperty("last_frame_image_url")
  private String lastFrameImageUrl;

  private final Map<String, JsonNode> extraFields = new LinkedHashMap<String, JsonNode>();

  /** Returns the task ID. */
  public String getId() {
    return id;
  }

  /** Returns the current task status. */
  public TaskStatus getStatus() {
    return new TaskStatus(status == null ? "" : status);
  }

  /** Returns the task error message, if the task failed. */
  public String getError() {
    return error;
  }

  /** Returns the generated video results, when present. */
  public List<Video> getVideos() {
    return videos == null ? null : Collections.unmodifiableList(videos);
  }

  /** Returns first frame image URL, when present. */
  public String getFirstFrameImageUrl() {
    return firstFrameImageUrl;
  }

  /** Returns last frame image URL, when present. */
  public String getLastFrameImageUrl() {
    return lastFrameImageUrl;
  }

  /** Returns unrecognized response fields preserved from the API response. */
  @JsonAnyGetter
  public Map<String, JsonNode> extraFields() {
    return Collections.unmodifiableMap(extraFields);
  }

  /** Ensures a completed response contains its expected result field. */
  public void ensureResultPresent() {
    if (videos == null) {
      throw new ValidationException("completed task response is missing videos");
    }
  }

  @JsonAnySetter
  void putExtraField(String name, JsonNode value) {
    extraFields.put(name, value);
  }
}
