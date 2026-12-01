import type { HttpClient, PollingOptions, RequestOptions } from '@runapi.ai/core';
import { compactParams } from '@runapi.ai/core';
import { pollUntilComplete } from '@runapi.ai/core/internal';
import type {
  CompletedAudioToVideoResponse,
  AudioToVideoParams,
  AudioToVideoResponse,
  TaskCreateResponse,
} from '../types';

const ENDPOINT = '/api/v1/ltx_video/audio_to_video';

/** Submit and retrieve audio-to-video tasks. */
export class AudioToVideo {
  constructor(private readonly http: HttpClient) {}

  /**
   * Create an audio-to-video task and wait until complete.
   * @param params Edit-video parameters.
   * @param options Per-request and polling overrides.
   * @returns The completed task with videos.
   */
  async run(params: AudioToVideoParams, options?: RequestOptions & PollingOptions): Promise<CompletedAudioToVideoResponse> {
    const { id } = await this.create(params, options);
    const response = await pollUntilComplete<AudioToVideoResponse>(() => this.get(id, options), {
      maxWaitMs: options?.maxWaitMs,
      pollIntervalMs: options?.pollIntervalMs,
    });
    return response as CompletedAudioToVideoResponse;
  }

  /**
   * Create an audio-to-video task; returns immediately with a task id.
   * @param params Edit-video parameters.
   * @param options Per-request overrides.
   * @returns The task creation result with id.
   */
  async create(params: AudioToVideoParams, options?: RequestOptions): Promise<TaskCreateResponse> {
    const body = compactParams(params);
    return this.http.request<TaskCreateResponse>('POST', ENDPOINT, {
      body,
      ...options,
    });
  }

  /**
   * Fetch the current status of an audio-to-video task.
   * @param id The task id.
   * @param options Per-request overrides.
   * @returns The current audio-to-video task status.
   */
  async get(id: string, options?: RequestOptions): Promise<AudioToVideoResponse> {
    return this.http.request<AudioToVideoResponse>('GET', `${ENDPOINT}/${id}`, options ?? {});
  }
}
