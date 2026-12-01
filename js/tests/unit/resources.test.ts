import { describe, expect, it, vi } from 'vitest';
import type { HttpClient } from '@runapi.ai/core';
import { TextToVideo } from '../../src/resources/text-to-video';
import { ImageToVideo } from '../../src/resources/image-to-video';
import { AudioToVideo } from '../../src/resources/audio-to-video';
describe('LTX Video resources', () => {
 it('text_to_video submits and decodes tasks', async () => {
  const http: HttpClient = { request: vi.fn() };
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }], first_frame_image_url: 'https://cdn.runapi.ai/first.jpg' });
  const resource = new TextToVideo(http);
  const created = await resource.create({ model: 'ltx-2.5-fast-text-to-video', prompt: 'A river at dawn' });
  expect(created.id).toBe('ltx_task');
  expect(http.request).toHaveBeenCalledWith('POST', '/api/v1/ltx_video/text_to_video', { body: { model: 'ltx-2.5-fast-text-to-video', prompt: 'A river at dawn' } });
  const result = await resource.get(created.id);
  expect(http.request).toHaveBeenLastCalledWith('GET', '/api/v1/ltx_video/text_to_video/ltx_task', {});
  expect(result.videos?.[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
  expect(result.first_frame_image_url).toBe('https://cdn.runapi.ai/first.jpg');
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }] });
  expect((await resource.run({ model: 'ltx-2.5-fast-text-to-video', prompt: 'A river at dawn' })).videos[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
 });
 it('image_to_video submits and decodes tasks', async () => {
  const http: HttpClient = { request: vi.fn() };
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }], first_frame_image_url: 'https://cdn.runapi.ai/first.jpg' });
  const resource = new ImageToVideo(http);
  const created = await resource.create({ model: 'ltx-2.5-fast-image-to-video', prompt: 'A river at dawn', source_image_url: 'https://cdn.runapi.ai/image.jpg' });
  expect(created.id).toBe('ltx_task');
  expect(http.request).toHaveBeenCalledWith('POST', '/api/v1/ltx_video/image_to_video', { body: { model: 'ltx-2.5-fast-image-to-video', prompt: 'A river at dawn', source_image_url: 'https://cdn.runapi.ai/image.jpg' } });
  const result = await resource.get(created.id);
  expect(http.request).toHaveBeenLastCalledWith('GET', '/api/v1/ltx_video/image_to_video/ltx_task', {});
  expect(result.videos?.[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
  expect(result.first_frame_image_url).toBe('https://cdn.runapi.ai/first.jpg');
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }] });
  expect((await resource.run({ model: 'ltx-2.5-fast-image-to-video', prompt: 'A river at dawn', source_image_url: 'https://cdn.runapi.ai/image.jpg' })).videos[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
 });
 it('audio_to_video submits and decodes tasks', async () => {
  const http: HttpClient = { request: vi.fn() };
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }], first_frame_image_url: 'https://cdn.runapi.ai/first.jpg' });
  const resource = new AudioToVideo(http);
  const created = await resource.create({ model: 'ltx-2.5-fast-audio-to-video', prompt: 'A river at dawn', source_audio_url: 'https://cdn.runapi.ai/audio.mp3', duration_seconds: 2.01 });
  expect(created.id).toBe('ltx_task');
  expect(http.request).toHaveBeenCalledWith('POST', '/api/v1/ltx_video/audio_to_video', { body: { model: 'ltx-2.5-fast-audio-to-video', prompt: 'A river at dawn', source_audio_url: 'https://cdn.runapi.ai/audio.mp3', duration_seconds: 2.01 } });
  const result = await resource.get(created.id);
  expect(http.request).toHaveBeenLastCalledWith('GET', '/api/v1/ltx_video/audio_to_video/ltx_task', {});
  expect(result.videos?.[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
  expect(result.first_frame_image_url).toBe('https://cdn.runapi.ai/first.jpg');
  vi.mocked(http.request).mockResolvedValueOnce({ id: 'ltx_task' }).mockResolvedValueOnce({ id: 'ltx_task', status: 'completed', videos: [{ url: 'https://cdn.runapi.ai/result.mp4' }] });
  expect((await resource.run({ model: 'ltx-2.5-fast-audio-to-video', prompt: 'A river at dawn', source_audio_url: 'https://cdn.runapi.ai/audio.mp3' })).videos[0]?.url).toBe('https://cdn.runapi.ai/result.mp4');
 });
});
