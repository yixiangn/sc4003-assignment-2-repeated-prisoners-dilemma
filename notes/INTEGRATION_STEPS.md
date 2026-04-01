# Integration Steps

1. Open `src/ThreePrisonersDilemma.java`.
2. Add your custom player class near the other example player classes.
3. Increase `numPlayers` by 1.
4. Add a new case in `makePlayer()` that returns your player.
5. Compile and run from `src/`:
   - `javac ThreePrisonersDilemma.java`
   - `java ThreePrisonersDilemma`
6. Commit after every meaningful change.

## Recommended branching
- `main` -> stable working version
- `experiment/*` -> testing major strategy variants

Example:
- `experiment/baseline-threshold`
- `experiment/forgiveness-rule`
- `experiment/endgame-logic`
