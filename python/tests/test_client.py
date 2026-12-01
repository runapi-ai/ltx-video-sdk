import pytest

from runapi.ltx_video import LtxVideoClient


class FakeHttp:
    def __init__(self):
        self.calls = []

    def request(self, method, path, body=None, options=None):
        self.calls.append((method, path, body))
        return {
            "id": "ltx_task",
            "status": "completed",
            "videos": [{"url": "https://cdn.runapi.ai/result.mp4"}],
            "first_frame_image_url": "https://cdn.runapi.ai/first.jpg",
        }


@pytest.mark.parametrize("endpoint", ["text_to_video", "image_to_video", "audio_to_video"])
def test_resource_http(endpoint):
    http = FakeHttp()
    client = LtxVideoClient(api_key="test", http_client=http)
    resource = getattr(client, endpoint)
    body = {
        "model": "ltx-2.5-fast-" + endpoint.replace("_", "-"),
        "prompt": "A river at dawn",
    }
    if endpoint == "image_to_video":
        body["source_image_url"] = "https://cdn.runapi.ai/public/samples/image.jpg"
    if endpoint == "audio_to_video":
        body.update(
            source_audio_url="https://cdn.runapi.ai/public/samples/voice.mp3",
            duration_seconds=2.01,
        )

    created = resource.create(**body)
    assert created.id == "ltx_task"
    assert http.calls[-1] == ("post", "/api/v1/ltx_video/" + endpoint, body)
    result = resource.get(created.id)
    assert http.calls[-1] == (
        "get", "/api/v1/ltx_video/" + endpoint + "/ltx_task", None
    )
    assert result.videos[0].url == "https://cdn.runapi.ai/result.mp4"
    assert result.first_frame_image_url == "https://cdn.runapi.ai/first.jpg"
    assert resource.run(**body).videos[0].url == "https://cdn.runapi.ai/result.mp4"
