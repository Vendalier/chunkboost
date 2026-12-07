# chunkboost

NeoForge 1.21.1 mod that speeds up chunk loading and saving in modpacks:

1. **Async chunk saving.** In singleplayer vanilla keeps `sync-chunk-writes=true`,
   so every region-file write blocks the server thread. ChunkBoost flips that flag at
   server start via reflection (graceful no-op if the field moves in a future version).
2. **Uncapped chunk streaming.** Since 1.20.2 the client tells the server how many chunks
   it wants per batch, and vanilla shrinks that number when FPS drops - exactly when you
   fly into new terrain. A client mixin (require = 0) pins the batch size to a fixed value.

Config (`config/chunkboost-common.toml`):

- `disableSyncChunkWrites` (default true)
- `clientChunkBatchSize` (default 100, 0 = vanilla behavior)

Builds happen automatically via GitHub Actions on every push; artifacts land in
[Releases](../../releases).
