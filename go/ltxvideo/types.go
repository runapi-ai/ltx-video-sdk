package ltxvideo

import "github.com/runapi-ai/core-sdk/go/core"

type TextToVideoModel string

type ImageToVideoModel string

type AudioToVideoModel string

type TaskStatus string
type AsyncTaskResponse struct {
	Usage  *core.TaskUsage `json:"usage,omitempty"`
	ID     string          `json:"id"`
	Status TaskStatus      `json:"status"`
	Error  string          `json:"error,omitempty"`
}

func (r AsyncTaskResponse) GetID() string     { return r.ID }
func (r AsyncTaskResponse) GetStatus() string { return string(r.Status) }
func (r AsyncTaskResponse) GetError() string  { return r.Error }

type Video struct {
	URL string `json:"url"`
}
type TextToVideoResponse struct {
	AsyncTaskResponse
	Videos             []Video `json:"videos,omitempty"`
	FirstFrameImageURL string  `json:"first_frame_image_url,omitempty"`
	LastFrameImageURL  string  `json:"last_frame_image_url,omitempty"`
}
type ImageToVideoResponse = TextToVideoResponse
type AudioToVideoResponse = TextToVideoResponse

type TextToVideoParams struct {
	Model            TextToVideoModel `json:"model" help:"required; model"`
	Prompt           string           `json:"prompt" help:"required; prompt"`
	OutputResolution string           `json:"output_resolution,omitempty" help:"optional; output resolution"`
	DurationSeconds  *int             `json:"duration_seconds,omitempty" help:"optional; duration seconds"`
	FPS              *int             `json:"fps,omitempty" help:"optional; fps"`
	Seed             *int             `json:"seed,omitempty" help:"optional; seed"`
	CallbackURL      string           `json:"callback_url,omitempty" help:"optional; callback url"`
	AspectRatio      string           `json:"aspect_ratio,omitempty" help:"optional; aspect ratio"`
}

type ImageToVideoParams struct {
	Model            ImageToVideoModel `json:"model" help:"required; model"`
	Prompt           string            `json:"prompt" help:"required; prompt"`
	OutputResolution string            `json:"output_resolution,omitempty" help:"optional; output resolution"`
	DurationSeconds  *int              `json:"duration_seconds,omitempty" help:"optional; duration seconds"`
	FPS              *int              `json:"fps,omitempty" help:"optional; fps"`
	Seed             *int              `json:"seed,omitempty" help:"optional; seed"`
	CallbackURL      string            `json:"callback_url,omitempty" help:"optional; callback url"`
	SourceImageURL   string            `json:"source_image_url" help:"required; source image url"`
}

type AudioToVideoParams struct {
	Model            AudioToVideoModel `json:"model" help:"required; model"`
	Prompt           string            `json:"prompt" help:"required; prompt"`
	OutputResolution string            `json:"output_resolution,omitempty" help:"optional; output resolution"`
	DurationSeconds  *float64          `json:"duration_seconds,omitempty" help:"optional; duration seconds"`
	FPS              *int              `json:"fps,omitempty" help:"optional; fps"`
	Seed             *int              `json:"seed,omitempty" help:"optional; seed"`
	CallbackURL      string            `json:"callback_url,omitempty" help:"optional; callback url"`
	SourceImageURL   string            `json:"source_image_url,omitempty" help:"optional; source image url"`
	SourceAudioURL   string            `json:"source_audio_url" help:"required; source audio url"`
}
