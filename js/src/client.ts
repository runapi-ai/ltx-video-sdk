import { BaseClient, type ClientOptions } from '@runapi.ai/core';
import { TextToVideo } from './resources/text-to-video';
import { ImageToVideo } from './resources/image-to-video';
import { AudioToVideo } from './resources/audio-to-video';

/** LTX Video generation client. */
export class LtxVideoClient extends BaseClient {
  public readonly textToVideo: TextToVideo;
  public readonly imageToVideo: ImageToVideo;
  public readonly audioToVideo: AudioToVideo;
  constructor(options: ClientOptions = {}) {
    super(options);
    this.textToVideo = new TextToVideo(this.http);
    this.imageToVideo = new ImageToVideo(this.http);
    this.audioToVideo = new AudioToVideo(this.http);
  }
}
