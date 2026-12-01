package ltxvideo

import (
	"context"
	"encoding/json"
	"github.com/runapi-ai/core-sdk/go/core"
	"testing"
)

type stubHTTP struct {
	method, path string
	body         any
}

func (s *stubHTTP) Request(_ context.Context, method, path string, opts *core.HTTPRequestOptions) (json.RawMessage, error) {
	s.method = method
	s.path = path
	if opts != nil {
		s.body = opts.Body
	}
	return json.RawMessage(`{"id":"ltx_task","status":"completed","videos":[{"url":"https://cdn.runapi.ai/result.mp4"}],"first_frame_image_url":"https://cdn.runapi.ai/first.jpg"}`), nil
}
func TestTextToVideoHTTP(t *testing.T) {
	stub := &stubHTTP{}
	client := NewClientWithHTTP(stub)
	created, err := client.TextToVideo.Create(context.Background(), TextToVideoParams{Model: "ltx-2.5-fast-text-to-video", Prompt: "A river at dawn"})
	if err != nil || created.ID != "ltx_task" {
		t.Fatalf("create: %v %v", created, err)
	}
	if stub.method != "POST" || stub.path != "/api/v1/ltx_video/text_to_video" {
		t.Fatalf("request: %s %s", stub.method, stub.path)
	}
	body := stub.body.(map[string]any)
	if body["model"] != "ltx-2.5-fast-text-to-video" || body["prompt"] != "A river at dawn" {
		t.Fatalf("body: %#v", body)
	}
	result, err := client.TextToVideo.Get(context.Background(), "ltx_task")
	if err != nil || len(result.Videos) != 1 || result.FirstFrameImageURL == "" {
		t.Fatalf("get: %v %v", result, err)
	}
	if stub.method != "GET" || stub.path != "/api/v1/ltx_video/text_to_video/ltx_task" {
		t.Fatalf("get path: %s %s", stub.method, stub.path)
	}
	result, err = client.TextToVideo.Run(context.Background(), TextToVideoParams{Model: "ltx-2.5-fast-text-to-video", Prompt: "A river at dawn"})
	if err != nil || len(result.Videos) != 1 {
		t.Fatalf("run: %v %v", result, err)
	}

}
func TestImageToVideoHTTP(t *testing.T) {
	stub := &stubHTTP{}
	client := NewClientWithHTTP(stub)
	created, err := client.ImageToVideo.Create(context.Background(), ImageToVideoParams{Model: "ltx-2.5-fast-image-to-video", Prompt: "A river at dawn", SourceImageURL: "https://cdn.runapi.ai/image.jpg"})
	if err != nil || created.ID != "ltx_task" {
		t.Fatalf("create: %v %v", created, err)
	}
	if stub.method != "POST" || stub.path != "/api/v1/ltx_video/image_to_video" {
		t.Fatalf("request: %s %s", stub.method, stub.path)
	}
	body := stub.body.(map[string]any)
	if body["model"] != "ltx-2.5-fast-image-to-video" || body["prompt"] != "A river at dawn" {
		t.Fatalf("body: %#v", body)
	}
	result, err := client.ImageToVideo.Get(context.Background(), "ltx_task")
	if err != nil || len(result.Videos) != 1 || result.FirstFrameImageURL == "" {
		t.Fatalf("get: %v %v", result, err)
	}
	if stub.method != "GET" || stub.path != "/api/v1/ltx_video/image_to_video/ltx_task" {
		t.Fatalf("get path: %s %s", stub.method, stub.path)
	}
	result, err = client.ImageToVideo.Run(context.Background(), ImageToVideoParams{Model: "ltx-2.5-fast-image-to-video", Prompt: "A river at dawn"})
	if err != nil || len(result.Videos) != 1 {
		t.Fatalf("run: %v %v", result, err)
	}

}
func TestAudioToVideoHTTP(t *testing.T) {
	stub := &stubHTTP{}
	client := NewClientWithHTTP(stub)
	duration := 2.01
	created, err := client.AudioToVideo.Create(context.Background(), AudioToVideoParams{Model: "ltx-2.5-fast-audio-to-video", Prompt: "A river at dawn", SourceAudioURL: "https://cdn.runapi.ai/audio.mp3", DurationSeconds: &duration})
	if err != nil || created.ID != "ltx_task" {
		t.Fatalf("create: %v %v", created, err)
	}
	if stub.method != "POST" || stub.path != "/api/v1/ltx_video/audio_to_video" {
		t.Fatalf("request: %s %s", stub.method, stub.path)
	}
	body := stub.body.(map[string]any)
	if body["model"] != "ltx-2.5-fast-audio-to-video" || body["prompt"] != "A river at dawn" {
		t.Fatalf("body: %#v", body)
	}
	if body["duration_seconds"] != 2.01 {
		t.Fatalf("fractional duration: %#v", body)
	}
	result, err := client.AudioToVideo.Get(context.Background(), "ltx_task")
	if err != nil || len(result.Videos) != 1 || result.FirstFrameImageURL == "" {
		t.Fatalf("get: %v %v", result, err)
	}
	if stub.method != "GET" || stub.path != "/api/v1/ltx_video/audio_to_video/ltx_task" {
		t.Fatalf("get path: %s %s", stub.method, stub.path)
	}
	result, err = client.AudioToVideo.Run(context.Background(), AudioToVideoParams{Model: "ltx-2.5-fast-audio-to-video", Prompt: "A river at dawn"})
	if err != nil || len(result.Videos) != 1 {
		t.Fatalf("run: %v %v", result, err)
	}

}
