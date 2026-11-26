# Raid Captain Bad Omen

Fabric mod for Minecraft Java Edition **26.3**.

When a player kills a pillager wearing the raid captain's white banner while that pillager is inside an active raid, the player receives **Bad Omen I** for 5 minutes (6,000 ticks). This lets the player start another raid after the current raid ends.

## Build

Requires JDK 25 and Gradle 9.6.0.

```bash
gradle build
```

The distributable mod JAR is created in `build/libs/`.

GitHub Actions builds the mod automatically on every push to `main` and uploads the JAR as the `RaidCaptainBadOmen` workflow artifact.
