import { describe, expect, it } from 'vitest';
import { LtxVideoClient } from '../src';

describe('LtxVideoClient', () => {
  it('exposes video resources', () => {
    const client = new LtxVideoClient({ apiKey: 'test-key' });

    expect(client.textToVideo).toBeDefined();
    expect(client.imageToVideo).toBeDefined();
    expect(client.audioToVideo).toBeDefined();
  });
});
