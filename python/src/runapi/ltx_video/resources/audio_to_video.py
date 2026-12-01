"""LtxVideo audio-to-video resource."""

from __future__ import annotations

from typing import Any, Optional

from runapi.core import Resource, RequestOptions

from ..types import (
    CompletedAudioToVideoResponse,
    AudioToVideoResponse,
)


class AudioToVideo(Resource):
    """Generate a video from source audio with LTX Video."""

    ENDPOINT = "/api/v1/ltx_video/audio_to_video"

    RESPONSE_CLASS = AudioToVideoResponse
    COMPLETED_RESPONSE_CLASS = CompletedAudioToVideoResponse
    def run(self, options: Optional[RequestOptions] = None, **params: Any) -> Any:
        """Create an audio-to-video task and poll until it completes.

        Args:
            **params: Audio-to-video parameters (model, prompt, source_audio_url, ...).

        Returns:
            The completed task with videos.
        """
        task = self.create(options=options, **params)
        return self._poll_until_complete(lambda: self.get(task.id, options=options))

    def create(self, options: Optional[RequestOptions] = None, **params: Any) -> Any:
        """Create an audio-to-video task and return immediately with an ``id``.

        Args:
            **params: Audio-to-video parameters (model, prompt, source_audio_url, ...).

        Returns:
            The task creation result with an id.
        """
        compacted = self._compact_params(params)
        return self._request("post", self.ENDPOINT, body=compacted, options=options)

    def get(self, id: str, options: Optional[RequestOptions] = None) -> Any:
        """Fetch the current status of an audio-to-video task.

        Args:
            id: The task id.

        Returns:
            The current task status.
        """
        return self._request("get", f"{self.ENDPOINT}/{id}", options=options)
