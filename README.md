# SC4003 Assignment 2 - Repeated Prisoners' Dilemma

This repository is a clean working space for **SC4003/CZ4046/CE4046 Assignment 2**.

## What the assignment asks for
- Design a strategy for the **three-player repeated Prisoners' Dilemma**.
- The tournament runs matches of roughly **90-110 rounds**.
- Your grade depends mostly on how well your player performs in tournament play, with the rest based on report/code clarity.

## Repo purpose
This repo is meant to help you:
1. keep your work versioned from the start,
2. test strategy ideas safely,
3. preserve an audit trail of experiments,
4. prepare a cleaner portfolio artifact later.

## Important note
Keep this repository **private until the assignment has been graded/released**.
Making a school assignment public before the deadline can create academic integrity risks.

## Suggested workflow
1. Leave `reference/ThreePrisonersDilemma_original.java` untouched.
2. Do all testing in `src/ThreePrisonersDilemma.java`.
3. Add your own player class inside `src/ThreePrisonersDilemma.java`.
4. Update `makePlayer()` and `numPlayers` so the tournament includes your player.
5. Record experiment notes in `notes/STRATEGY_PLAN.md`.
6. Record benchmark findings in `results/` or commit history.
7. Draft the report in `report/REPORT_OUTLINE.md`.

## Minimal compile + run
From the `src/` folder:

```bash
javac ThreePrisonersDilemma.java
java ThreePrisonersDilemma
```

## GitHub workflow suggestion
Useful commit pattern:
- `init repo with assignment skeleton`
- `add baseline reference files`
- `add first custom player`
- `tune retaliation threshold`
- `add evaluation notes`
- `draft report outline`

## Next recommended milestone
Implement a first **baseline custom player** that:
- cooperates initially,
- tracks opponent defect rates,
- punishes obvious exploitation,
- forgives occasionally if both opponents return to cooperation.

That gives you a reasonable starting point before more advanced tuning.
