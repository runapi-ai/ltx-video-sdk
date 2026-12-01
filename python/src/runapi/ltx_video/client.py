"""LtxVideo client."""

from __future__ import annotations

from typing import Any, Optional

from runapi.core import ProviderClient

from .resources.audio_to_video import AudioToVideo
from .resources.image_to_video import ImageToVideo
from .resources.text_to_video import TextToVideo


class LtxVideoClient(ProviderClient):
    """LtxVideo text-to-video, image-to-video, and audio-to-video client.

    Example::

        client = LtxVideoClient(api_key="sk-...")
        result = client.text_to_video.run(
            model="ltx-2.5-fast-text-to-video", prompt="A horse galloping on a beach"
        )
    """

    def __init__(self, api_key: Optional[str] = None, **options: Any) -> None:
        super().__init__(api_key, **options)
        http = self._http
        self.text_to_video = TextToVideo(http)
        self.image_to_video = ImageToVideo(http)
        self.audio_to_video = AudioToVideo(http)
