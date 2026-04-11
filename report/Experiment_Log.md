## Experiment Log — Version 1

Strategy name: BalancedPlayer
Core idea:

cooperate on the first round
defend against strong or repeated defection
remain forgiving enough to recover cooperation

Observed result from first tournament run:

final rank: 3rd of 7
below T4TPlayer
below TolerantPlayer
above NicePlayer, FreakyPlayer, RandomPlayer, and NastyPlayer

Noteworthy observations:

strong self-play performance (BalancedPlayer, BalancedPlayer, BalancedPlayer scored 6.0 each)
good compatibility with cooperative / reciprocity-based players
likely too soft against aggressive or mixed-defection environments
suggests a useful baseline, but not yet a strong final tournament agent
Early interpretation for report

A cooperation-first strategy is viable in this tournament because preserving mutual cooperation can generate high average payoff. However, the first result suggests that being merely cooperative and forgiving is not enough. A stronger strategy likely needs more precise punishment of repeated or patterned defection, especially in the three-player case where only one opponent may defect while the other remains cooperative.

That paragraph is report-worthy already.

## Experiment Log — Version 2

Strategy name: BalancedPlayerV2

Design change from V1:

increased sensitivity to repeated recent defection
defects when an opponent’s recent or overall defect rate becomes high
still cooperates when both opponents are cooperative
still preserves strong self-play

Observed outcome from this run:

rank: 2nd out of 8
behind only T4TPlayer
improved over BalancedPlayer
remained fully cooperative in self-play and cooperative environments

Interpretation:
Version 2 improved on the baseline by punishing recurring defection more consistently, while still allowing cooperation to persist in stable environments. This suggests that in the three-player repeated Prisoners’ Dilemma, a successful strategy must balance two goals: preserving mutual cooperation and responding firmly to repeated exploitation.

Useful report insight

In the three-player setting, the main challenge is not simply whether to cooperate or defect, but how strongly to react when only one opponent defects while the other continues to cooperate. A strategy that is too lenient becomes exploitable, while one that is too harsh may destroy long-term cooperative payoff.

## Report-ready findings

You should save this almost directly.

Evaluation summary

To reduce noise from randomness in match length and stochastic baseline strategies, the agent was evaluated using repeated batch tournaments rather than a single tournament run. This was necessary because the provided framework includes random match lengths and randomized behaviour in some built-in players. The batch results showed that both proposed custom strategies consistently outperformed the built-in example strategies over 100 and 300 tournaments. The strongest overall performer among the tested custom agents was BalancedPlayer, which achieved the highest average score over 300 tournaments. The experimental file includes both custom strategies and the batch evaluation harness used for repeated testing.

## What is noteworthy for the report

These are worth keeping:

Single-run tournament results were noisy and sometimes misleading.
Batch testing gave a much more stable picture of agent quality.
Both custom players beat TolerantPlayer and T4TPlayer on average in the larger runs.
BalancedPlayer seems to strike the best tradeoff between cooperation maintenance and defensive response.
BalancedPlayerV2 may be slightly overreactive in some situations, which could reduce long-run payoff despite being strong.

Report notes to save now

## You should write this down now:

Result update: Larger-scale testing shifted the preferred candidate again. In the 1000-tournament run, AdaptivePlayerV3 outperformed both earlier custom agents, showing that repeated large-batch evaluation is necessary before selecting a final strategy. This suggests that temporary punishment with recovery is stronger than both the milder baseline and the more threshold-driven V2.

Interpretation: The strongest-performing custom strategy so far is one that combines cooperation-first behavior with temporary punishment and selective forgiveness. This supports the idea that, in the 3-player repeated dilemma, robustness comes from balancing deterrence and recovery rather than maximizing aggression alone.

## Report notes to save now

Use these:

Robustness result: When the opponent pool was expanded to include harsher synthetic student-like agents, grim-style retaliation strategies outperformed the earlier custom agents. This indicated that temporary punishment alone was not always sufficient against long-memory retaliatory opponents.

Design implication: The next refinement should preserve V3’s cooperative behavior in peaceful environments while adding stronger escalation against sustained or coordinated defection.

This was a really good test. It exposed a real weakness instead of giving false confidence.

What to save for the report

Use this almost directly:

Result update: In the expanded robustness pool, AdaptivePlayerV4 became the strongest custom strategy and ranked second overall behind GrudgerPlayer. Compared with AdaptivePlayerV3, V4 achieved a higher average score, better average rank, and more first-place finishes. This indicates that adding stronger escalation against sustained or coordinated defection improved robustness against long-memory retaliatory agents.

Interpretation: The results suggest that a successful strategy in the three-player repeated Prisoners’ Dilemma should not rely only on temporary punishment. Against harsher opponent pools, stronger long-memory retaliation becomes important. However, a fully grim strategy may be too rigid for a mixed tournament. AdaptivePlayerV4 appears to offer a better balance between cooperation, deterrence, and recovery

Also save this methodology note

Methodology insight: As the opponent pool became more demanding, the preferred custom strategy changed from BalancedPlayer to BalancedPlayerV2, then to AdaptivePlayerV3, and finally to AdaptivePlayerV4. This showed that larger and broader evaluation pools were necessary before selecting a final submission strategy.

## Save this note for the report

Focused contender evaluation: After broad-pool testing, a top-contender-only pool was used to compare the strongest candidate strategies directly. This reduced the influence of weak baseline agents and gave a clearer picture of how the final candidate performed against the most competitive strategies.

## Report note to save now

Use this:

Focused contender result: In the elite contender-only pool, all top strategies obtained identical average scores. This indicated that the strongest candidates all maintained stable mutual cooperation against one another, and that the true performance differences arose mainly in broader mixed-strategy environments rather than direct contender-only play.

Run V5 once on the broad 1000-tournament pool, and that should be enough to make the final choice.

## Final evaluation conclusion:
After progressively expanding the testing pool and increasing the number of tournament repetitions, the strongest custom strategy was AdaptivePlayerV5. In the final broad 1000-tournament evaluation, it ranked second overall and was only marginally behind the best synthetic benchmark (GrudgerPlayer). Compared with earlier versions, V5 achieved the best balance between early cooperation, limited forgiveness, and strong long-memory retaliation against sustained defection.

Design interpretation:
The final results suggest that, in the three-player repeated Prisoners’ Dilemma, strong tournament performance comes from combining:

cooperative opening behaviour
tolerance for rare isolated defections
rapid escalation against repeated or coordinated defection
persistent punishment once the environment is judged unsafe

This makes V5 more robust than the earlier balanced and temporary-punishment strategies, while still being slightly more flexible than a pure grim-trigger agent.

What this says about likely class performance

We cannot guarantee how it will do against other students, but your testing now gives a strong basis for confidence:

against simple built-in agents, your custom agents became top performers
against a broader synthetic student-like pool, V5 rose to 2nd overall
against elite contenders, top strategies mostly tied through mutual cooperation
V5 stayed near the very top throughout the later evaluations

That is about as good a pre-submission position as you can realistically get.

## Report note to save

Final submitted strategy: The final agent was extracted from the tournament testing framework into a standalone player class for submission, while the larger experimental file was retained separately for evaluation and benchmarking. This ensured compliance with the required submission format while preserving the full testing environment. 