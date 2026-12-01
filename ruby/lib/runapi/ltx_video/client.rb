# frozen_string_literal: true

module RunApi
  module LtxVideo
    # LTX Video generation API client.
    #
    # @example
    #   client = RunApi::LtxVideo::Client.new(api_key: "your-api-key")
    #   result = client.text_to_video.run(
    #     model: "ltx-2.5-fast-text-to-video", prompt: "A horse galloping across a sunset beach"
    #   )
    class Client < RunApi::Core::Client
      # @return [Resources::TextToVideo] Generate video from text.
      attr_reader :text_to_video
      # @return [Resources::ImageToVideo] Image-to-video animation from a first-frame image.
      attr_reader :image_to_video
      # @return [Resources::AudioToVideo] Generate video from audio.
      attr_reader :audio_to_video

      def initialize(api_key: nil, **options)
        super
        @text_to_video = Resources::TextToVideo.new(http)
        @image_to_video = Resources::ImageToVideo.new(http)
        @audio_to_video = Resources::AudioToVideo.new(http)
      end
    end
  end
end
