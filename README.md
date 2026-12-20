# Talking Mobs

Fabric mod for Minecraft Java 1.21.11. Russian mob phrases appear in chat and temporarily above the mob.

## Build
The GitHub Actions workflow builds the mod on every push to `main`.
Open the repository's **Actions** tab, open the latest successful **Build Talking Mobs** run, and download the `TalkingMobs-1.21.11` artifact.

## Install
Put the resulting mod JAR in `.minecraft/mods`. Install Fabric Loader 0.18.1+ and Fabric API for Minecraft 1.21.11.

## Notes
This is the first prototype. It currently has phrase sets for creepers, zombies, skeletons, cows, pigs, sheep, and generic mobs. Proximity/random speech is probabilistic and rate-limited.
