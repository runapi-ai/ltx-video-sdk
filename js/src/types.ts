import type { AsyncTaskStatus, TaskResponse } from '@runapi.ai/core';
import type { modelValues } from './contract_gen';

export type LtxVideoTextToVideoModel = (typeof modelValues.textToVideo)[keyof typeof modelValues.textToVideo];
export type LtxVideoImageToVideoModel = (typeof modelValues.imageToVideo)[keyof typeof modelValues.imageToVideo];
export type LtxVideoAudioToVideoModel = (typeof modelValues.audioToVideo)[keyof typeof modelValues.audioToVideo];

export interface TextToVideoParams {
  model: LtxVideoTextToVideoModel;
  prompt: string;
  output_resolution?: string;
  duration_seconds?: number;
  fps?: number;
  seed?: number;
  callback_url?: string;
  aspect_ratio?: string;
}

export interface ImageToVideoParams {
  model: LtxVideoImageToVideoModel;
  prompt: string;
  output_resolution?: string;
  duration_seconds?: number;
  fps?: number;
  seed?: number;
  callback_url?: string;
  source_image_url: string;
}

export interface AudioToVideoParams {
  model: LtxVideoAudioToVideoModel;
  prompt: string;
  output_resolution?: string;
  duration_seconds?: number;
  fps?: number;
  seed?: number;
  callback_url?: string;
  source_image_url?: string;
  source_audio_url: string;
}

export interface TaskCreateResponse { id: string; status?: AsyncTaskStatus; }
export interface Video { url: string; }
export interface TextToVideoResponse extends TaskResponse {
 id: string;
 status: AsyncTaskStatus;
 videos?: Video[];
 first_frame_image_url?: string;
 last_frame_image_url?: string;
 error?: string;
 [key: string]: unknown;
}
export type CompletedTextToVideoResponse = TextToVideoResponse & { status: 'completed'; videos: Video[]; };
export type ImageToVideoResponse = TextToVideoResponse;
export type CompletedImageToVideoResponse = CompletedTextToVideoResponse;
export type AudioToVideoResponse = TextToVideoResponse;
export type CompletedAudioToVideoResponse = CompletedTextToVideoResponse;
