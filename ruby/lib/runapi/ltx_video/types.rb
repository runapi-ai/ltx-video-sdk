# frozen_string_literal: true

module RunApi
  module LtxVideo
    # Type definitions and constants for LTX Video generation.
    module Types
      # A generated video file with a download URL.
      class MediaUrl < RunApi::Core::BaseModel
        optional :url, String
      end

      class TextToVideoResponse < RunApi::Core::TaskResponse
        required :id, String
        optional :status, String, enum: -> { RunApi::Core::TaskResponse::Status::ALL }
        optional :first_frame_image_url, String
        optional :last_frame_image_url, String
        optional :videos, [-> { MediaUrl }]
        optional :error, String
      end

      # Narrowed response returned by +run()+ once polling observes +status: "completed"+.
      # +videos+ is required so consumers never have to null-check it on a successful task.
      class CompletedTextToVideoResponse < TextToVideoResponse
        required :videos, [-> { MediaUrl }]
      end

      ImageToVideoResponse = TextToVideoResponse
      CompletedImageToVideoResponse = CompletedTextToVideoResponse
      AudioToVideoResponse = TextToVideoResponse
      CompletedAudioToVideoResponse = CompletedTextToVideoResponse
    end
  end
end
