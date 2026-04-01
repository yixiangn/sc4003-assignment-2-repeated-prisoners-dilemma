# Strategy Plan

## Assignment goal
Build a strong player for the 3-player repeated Prisoners' Dilemma tournament.

## Baseline ideas to explore
- **Cooperative start**: begin with cooperation to benefit when paired with nice / tolerant agents.
- **Exploit detection**: if one or both opponents defect too often, increase punishment.
- **Majority response**: react more strongly when both opponents defect together.
- **Forgiveness**: allow a path back to cooperation if opponents calm down.
- **Endgame caution**: because round count is random (around 90-110), avoid overfitting to a fixed last-round trigger.

## Evaluation questions
1. Does the player get farmed by always-defect strategies?
2. Does it keep decent scores with cooperative / tolerant players?
3. Does it recover from noisy or mixed opponents?
4. Does it do reasonably well in self-play and duplicate matches?

## Logging suggestion
For each strategy tweak, record:
- what changed,
- why it changed,
- which baseline players improved/worsened,
- whether average tournament ranking improved.
