# frozen_string_literal: true

module RunApi
  module LtxVideo
    module Resources
      # LtxVideo audio-to-video resource.
      # Generate video from an audio track and optional opening image.
      class AudioToVideo
        include RunApi::Core::ResourceHelpers

        ENDPOINT = "/api/v1/ltx_video/audio_to_video"

        RESPONSE_CLASS = Types::AudioToVideoResponse
        COMPLETED_RESPONSE_CLASS = Types::CompletedAudioToVideoResponse

        def initialize(http)
          @http = http
        end

        # Create an audio-to-video task and wait until complete.
        #
        # @param params [Hash] audio-to-video parameters
        # @return [RunApi::LtxVideo::Types::CompletedAudioToVideoResponse] completed task with videos
        def run(options: nil, **params)
          task = create(options: options, **params)
          poll_until_complete { get(task.id, options: options) }
        end

        # Create an audio-to-video task.
        #
        # @param params [Hash] audio-to-video parameters
        # @return [RunApi::LtxVideo::Types::AudioToVideoResponse] task creation result with id
        def create(options: nil, **params)
          params = compact_params(params)
          request(:post, ENDPOINT, body: params, options: options)
        end

        # Get audio-to-video task status by task ID.
        #
        # @param id [String] task ID
        # @return [RunApi::LtxVideo::Types::AudioToVideoResponse] current task status
        def get(id, options: nil)
          request(:get, "#{ENDPOINT}/#{id}", options: options)
        end
      end
    end
  end
end
