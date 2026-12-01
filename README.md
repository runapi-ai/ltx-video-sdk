<p align="center"><a href="https://runapi.ai"><img src="https://runapi.ai/icon.svg" height="56" alt="RunAPI"></a></p>

<p align="center"><a href="https://github.com/runapi-ai/ltx-video-sdk">LTX Video API SDK for RunAPI</a></p>

LTX Video API SDKs for JavaScript, Python, Ruby, Go, Java, and PHP on RunAPI.

[![npm](https://img.shields.io/npm/v/@runapi.ai/ltx-video)](https://www.npmjs.com/package/@runapi.ai/ltx-video)
[![PyPI](https://img.shields.io/pypi/v/runapi-ltx-video)](https://pypi.org/project/runapi-ltx-video/)
[![RubyGems](https://img.shields.io/gem/v/runapi-ltx-video)](https://rubygems.org/gems/runapi-ltx-video)
[![Go Reference](https://pkg.go.dev/badge/github.com/runapi-ai/ltx-video-sdk/go.svg)](https://pkg.go.dev/github.com/runapi-ai/ltx-video-sdk/go)
[![License](https://img.shields.io/github/license/runapi-ai/ltx-video-sdk)](https://github.com/runapi-ai/ltx-video-sdk/blob/main/LICENSE)

Generate asynchronous videos from text, a source image, or source audio with the five LTX 2.5 Fast and Pro models.
Use `create()` and `get()` for asynchronous workflows, or `run()` to poll until completion.
Audio-to-video accepts a fractional `duration_seconds`; omit it to follow the source audio within the model limit.

## Install

```bash
npm install @runapi.ai/ltx-video
```

See the [SDK guides](https://runapi.ai/docs/resources/sdks) for Python, Ruby, Go, and Java installation.
The [PHP package](https://github.com/runapi-ai/ltx-video-php) has its own Composer installation guide.

## References

- [API reference](https://runapi.ai/docs/api/ltx-video/text-to-video)
- [Models and pricing](https://runapi.ai/models/ltx-video)

## License

Licensed under the Apache License, Version 2.0.
