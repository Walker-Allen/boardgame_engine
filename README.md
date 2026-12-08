# boardgame_engine

A multiplayer, turn-based board game engine written in Java. The engine is game-agnostic: each game is a separate rules module that plugs into shared infrastructure for turns, dice, and (eventually) networking.

The first game module is a classic territory-conquest game, with a larger World War II strategy game planned after that.

## Goals

- **Pluggable rules:** each game implements a common interface, so adding a game doesn't mean rewriting the engine.
- **Authoritative server:** clients send intended actions, and the server validates and applies them.
- **Deterministic and testable:** game logic is pure and immutable, dice are seeded, and every rule is covered by unit tests.
- **Replayable games:** state changes are recorded as an event log, which enables reconnects, replays, and undo.

## Project structure

| Module | Purpose |
|---|---|
| `engine-core` | Game-agnostic building blocks (dice, turn and phase machinery, shared interfaces). No dependencies. |
| `game-risk` | Rules for the first game: board, state, combat, and reinforcements. Depends on `engine-core`. |
| `server` | Networking, rooms, and persistence. Depends on both of the above. |

Dependencies only point one way: `engine-core` <- `game-risk` <- `server`.

## Getting started

**Requirements:** JDK 21 and Git. Gradle is included through the wrapper, so you don't need to install it.

```bash
git clone https://github.com/Walker-Allen/boardgame_engine.git
cd boardgame_engine
./gradlew build
```

On Windows PowerShell, use `.\gradlew build`. To run only the tests:

```bash
./gradlew test
```

## Disclaimer

This is an independent personal project for learning and portfolio purposes. It is not affiliated with or endorsed by any board game publisher. Names, art, and rules text from commercial games are not included.

## License

See [LICENSE](LICENSE).