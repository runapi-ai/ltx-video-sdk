# frozen_string_literal: true

require "runapi/core"
require_relative "ltx_video/types"
require_relative "ltx_video/resources/audio_to_video"
require_relative "ltx_video/resources/image_to_video"
require_relative "ltx_video/resources/text_to_video"
require_relative "ltx_video/client"

module RunApi
  module LtxVideo
    AuthenticationError = RunApi::Core::AuthenticationError
    RateLimitError = RunApi::Core::RateLimitError
    InsufficientCreditsError = RunApi::Core::InsufficientCreditsError
    NotFoundError = RunApi::Core::NotFoundError
    ValidationError = RunApi::Core::ValidationError
    TaskFailedError = RunApi::Core::TaskFailedError
    TaskTimeoutError = RunApi::Core::TaskTimeoutError
  end
end
