"""LtxVideo model lists, enums, and response models."""

from __future__ import annotations

from runapi.core import BaseModel, TaskResponse, optional, required



class MediaUrl(BaseModel):
    url = optional(str)


class TextToVideoResponse(TaskResponse):
    """Response for a video generation task."""

    id = required(str)
    status = optional(str, enum=lambda: TaskResponse.Status.ALL)
    first_frame_image_url = optional(str)
    last_frame_image_url = optional(str)
    videos = optional([lambda: MediaUrl])
    error = optional(str)


class CompletedTextToVideoResponse(TextToVideoResponse):
    """Narrowed response from ``run()`` once polling observes completion."""

    videos = required([lambda: MediaUrl])


ImageToVideoResponse = TextToVideoResponse
CompletedImageToVideoResponse = CompletedTextToVideoResponse
AudioToVideoResponse = TextToVideoResponse
CompletedAudioToVideoResponse = CompletedTextToVideoResponse
