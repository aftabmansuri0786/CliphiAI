# Cliphi AI backend (next phase)

The Android starter currently provides the UI and local video selection only.
Real AI clipping requires a deployed backend with:
- authenticated upload endpoint and object storage
- FFmpeg/ffprobe for media normalization and clip rendering
- speech-to-text (for example, a hosted Whisper-compatible service)
- scene/semantic ranking service to find candidate moments
- caption timing, rendering, job queue, and downloadable output URLs

Do not put Gemini, speech, storage, or other secret API keys inside the APK.
Use environment variables on the server. Only process videos you own or are
authorized to use. YouTube links must use permitted APIs/import paths; do not
bypass platform access controls or download restrictions.
