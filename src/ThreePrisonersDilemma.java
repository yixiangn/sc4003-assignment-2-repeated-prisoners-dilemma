public class ThreePrisonersDilemma {
	
	/* 
	 This Java program models the two-player Prisoner's Dilemma game.
	 We use the integer "0" to represent cooperation, and "1" to represent 
	 defection. 
	 
	 Recall that in the 2-players dilemma, U(DC) > U(CC) > U(DD) > U(CD), where
	 we give the payoff for the first player in the list. We want the three-player game 
	 to resemble the 2-player game whenever one player's response is fixed, and we
	 also want symmetry, so U(CCD) = U(CDC) etc. This gives the unique ordering
	 
	 U(DCC) > U(CCC) > U(DDC) > U(CDC) > U(DDD) > U(CDD)
	 
	 The payoffs for player 1 are given by the following matrix: */
	
	static int[][][] payoff = {  
		{{6,3},  //payoffs when first and second players cooperate 
		 {3,0}}, //payoffs when first player coops, second defects
		{{8,5},  //payoffs when first player defects, second coops
	     {5,2}}};//payoffs when first and second players defect
	
	/* 
	 So payoff[i][j][k] represents the payoff to player 1 when the first
	 player's action is i, the second player's action is j, and the
	 third player's action is k.
	 
	 In this simulation, triples of players will play each other repeatedly in a
	 'match'. A match consists of about 100 rounds, and your score from that match
	 is the average of the payoffs from each round of that match. For each round, your
	 strategy is given a list of the previous plays (so you can remember what your 
	 opponent did) and must compute the next action.  */
	
	
	abstract class Player {
		// This procedure takes in the number of rounds elapsed so far (n), and 
		// the previous plays in the match, and returns the appropriate action.
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			throw new RuntimeException("You need to override the selectAction method.");
		}
		
		// Used to extract the name of this player class.
		final String name() {
			String result = getClass().getName();
			return result.substring(result.indexOf('$')+1);
		}
	}
	
	class TournamentResult {
    float[] totalScore;
    int[] sortedOrder;

    TournamentResult(float[] totalScore, int[] sortedOrder) {
        this.totalScore = totalScore;
        this.sortedOrder = sortedOrder;
    }
}

	/* Here are four simple strategies: */
	
	class NicePlayer extends Player {
		//NicePlayer always cooperates
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			return 0; 
		}
	}
	
	class NastyPlayer extends Player {
		//NastyPlayer always defects
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			return 1; 
		}
	}
	
	class RandomPlayer extends Player {
		//RandomPlayer randomly picks his action each time
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (Math.random() < 0.5)
				return 0;  //cooperates half the time
			else
				return 1;  //defects half the time
		}
	}
	
	class TolerantPlayer extends Player {
		//TolerantPlayer looks at his opponents' histories, and only defects
		//if at least half of the other players' actions have been defects
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			int opponentCoop = 0;
			int opponentDefect = 0;
			for (int i=0; i<n; i++) {
				if (oppHistory1[i] == 0)
					opponentCoop = opponentCoop + 1;
				else
					opponentDefect = opponentDefect + 1;
			}
			for (int i=0; i<n; i++) {
				if (oppHistory2[i] == 0)
					opponentCoop = opponentCoop + 1;
				else
					opponentDefect = opponentDefect + 1;
			}
			if (opponentDefect > opponentCoop)
				return 1;
			else
				return 0;
		}
	}
	
	class FreakyPlayer extends Player {
		//FreakyPlayer determines, at the start of the match, 
		//either to always be nice or always be nasty. 
		//Note that this class has a non-trivial constructor.
		int action;
		FreakyPlayer() {
			if (Math.random() < 0.5)
				action = 0;  //cooperates half the time
			else
				action = 1;  //defects half the time
		}
		
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			return action;
		}	
	}

	class T4TPlayer extends Player {
		//Picks a random opponent at each play, 
		//and uses the 'tit-for-tat' strategy against them 
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n==0) return 0; //cooperate by default
			if (Math.random() < 0.5)
				return oppHistory1[n-1];
			else
				return oppHistory2[n-1];
		}	
	}
	class BalancedPlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int opp1Defects = 0;
			int opp2Defects = 0;
			for (int i = 0; i < n; i++) {
				if (oppHistory1[i] == 1) opp1Defects++;
				if (oppHistory2[i] == 1) opp2Defects++;
			}

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			if (last1 == 1 && last2 == 1) {
				return 1;
			}

			double opp1DefectRate = (double) opp1Defects / n;
			double opp2DefectRate = (double) opp2Defects / n;

			if (opp1DefectRate > 0.6 || opp2DefectRate > 0.6) {
				return 1;
			}

			if (last1 == 0 && last2 == 0) {
				return 0;
			}

			if (n >= 2) {
				int recentDefections = 0;
				for (int i = n - 2; i < n; i++) {
					if (oppHistory1[i] == 1) recentDefections++;
					if (oppHistory2[i] == 1) recentDefections++;
				}

				if (recentDefections >= 2) {
					return 1;
				}
			}

			return 0;
		}
	}	
	class BalancedPlayerV2 extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			int opp1Defects = 0;
			int opp2Defects = 0;

			for (int i = 0; i < n; i++) {
				if (oppHistory1[i] == 1) opp1Defects++;
				if (oppHistory2[i] == 1) opp2Defects++;
			}

			double rate1 = (double) opp1Defects / n;
			double rate2 = (double) opp2Defects / n;

			if (last1 == 0 && last2 == 0) {
				return 0;
			}

			if (last1 == 1 && last2 == 1) {
				return 1;
			}

			if (rate1 > 0.5 || rate2 > 0.5) {
				return 1;
			}

			if (n >= 3) {
				int opp1RecentDefects = 0;
				int opp2RecentDefects = 0;

				for (int i = n - 3; i < n; i++) {
					if (oppHistory1[i] == 1) opp1RecentDefects++;
					if (oppHistory2[i] == 1) opp2RecentDefects++;
				}

				if (opp1RecentDefects >= 2 || opp2RecentDefects >= 2) {
					return 1;
				}
			}

			return 0;
		}
	}
	class AdaptivePlayerV3 extends Player {
		int punishmentTurns = 0;

		int countDefects(int[] history, int n) {
			int count = 0;
			for (int i = 0; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int countRecentDefects(int[] history, int n, int window) {
			int count = 0;
			int start = Math.max(0, n - window);
			for (int i = start; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int countTrailingDefects(int[] history, int n) {
			int count = 0;
			for (int i = n - 1; i >= 0; i--) {
				if (history[i] == 1) count++;
				else break;
			}
			return count;
		}

		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			int def1 = countDefects(oppHistory1, n);
			int def2 = countDefects(oppHistory2, n);

			int recent1 = countRecentDefects(oppHistory1, n, 5);
			int recent2 = countRecentDefects(oppHistory2, n, 5);

			int streak1 = countTrailingDefects(oppHistory1, n);
			int streak2 = countTrailingDefects(oppHistory2, n);

			double rate1 = (double) def1 / n;
			double rate2 = (double) def2 / n;

			boolean bully1 = (rate1 > 0.65) || (recent1 >= 4) || (streak1 >= 2);
			boolean bully2 = (rate2 > 0.65) || (recent2 >= 4) || (streak2 >= 2);

			// If already punishing, keep defecting briefly unless peace clearly returns
			if (punishmentTurns > 0) {
				if (last1 == 0 && last2 == 0) {
					punishmentTurns = 0;
					return 0;
				} else {
					punishmentTurns--;
					return 1;
				}
			}

			// Stable cooperation -> cooperate
			if (last1 == 0 && last2 == 0 && recent1 <= 1 && recent2 <= 1) {
				return 0;
			}

			// Strong coordinated or repeated aggression -> punish for 2 rounds
			if ((last1 == 1 && last2 == 1) || bully1 || bully2) {
				punishmentTurns = 2;
				return 1;
			}

			// If only one opponent defected, distinguish isolated slip from recurring exploitation
			if (last1 != last2) {
				boolean isolated1 = (last1 == 1 && recent1 == 1 && rate1 < 0.20);
				boolean isolated2 = (last2 == 1 && recent2 == 1 && rate2 < 0.20);

				if (isolated1 || isolated2) {
					return 0; // forgive one-off defections from mostly cooperative opponents
				} else {
					punishmentTurns = 1;
					return 1;
				}
			}

			// Very cooperative environment -> cooperate
			if (rate1 < 0.15 && rate2 < 0.15) {
				return 0;
			}

			// Default to defense when uncertain
			return 1;
		}
	}
	class GrudgerPlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			for (int i = 0; i < n; i++) {
				if (oppHistory1[i] == 1 || oppHistory2[i] == 1) {
					return 1;
				}
			}
			return 0;
		}
	}

	class SoftGrudgerPlayer extends Player {
		int punishmentTurns = 0;

		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			if (punishmentTurns > 0) {
				punishmentTurns--;
				return 1;
			}

			if (oppHistory1[n - 1] == 1 || oppHistory2[n - 1] == 1) {
				punishmentTurns = 2; // current round + next 2 rounds total punishment feel
				return 1;
			}

			return 0;
		}
	}

	class AlternatorPlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			return n % 2;
		}
	}

	class ProbePlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0 || n == 1) return 0;

			// Probe every 6th round if environment seems peaceful
			if (n % 6 == 0) {
				int recentDefects = 0;
				int start = Math.max(0, n - 3);
				for (int i = start; i < n; i++) {
					if (oppHistory1[i] == 1) recentDefects++;
					if (oppHistory2[i] == 1) recentDefects++;
				}
				if (recentDefects == 0) return 1;
			}

			// If punished recently, return to cooperation
			if (oppHistory1[n - 1] == 1 || oppHistory2[n - 1] == 1) {
				return 0;
			}

			return 0;
		}
	}

	class MajorityRetaliatorPlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int window = Math.min(5, n);
			int coopCount = 0;
			int defectCount = 0;

			for (int i = n - window; i < n; i++) {
				if (oppHistory1[i] == 0) coopCount++;
				else defectCount++;

				if (oppHistory2[i] == 0) coopCount++;
				else defectCount++;
			}

			return defectCount > coopCount ? 1 : 0;
		}
	}

	class PavlovLikePlayer extends Player {
		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int myLast = myHistory[n - 1];
			int opp1Last = oppHistory1[n - 1];
			int opp2Last = oppHistory2[n - 1];

			int lastPayoff = payoff[myLast][opp1Last][opp2Last];

			// Win-stay, lose-shift
			if (lastPayoff >= 5) {
				return myLast;
			} else {
				return 1 - myLast;
			}
		}
	}
	class AdaptivePlayerV4 extends Player {
		boolean grimMode = false;
		int punishmentTurns = 0;

		int countDefects(int[] history, int n) {
			int count = 0;
			for (int i = 0; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int countRecentDefects(int[] history, int n, int window) {
			int count = 0;
			int start = Math.max(0, n - window);
			for (int i = start; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			int total1 = countDefects(oppHistory1, n);
			int total2 = countDefects(oppHistory2, n);

			int recent1 = countRecentDefects(oppHistory1, n, 5);
			int recent2 = countRecentDefects(oppHistory2, n, 5);

			double rate1 = (double) total1 / n;
			double rate2 = (double) total2 / n;

			// Permanent harsh mode once environment looks truly unsafe
			if (grimMode) {
				return 1;
			}

			// Escalate to grim mode on strong evidence of sustained exploitation
			boolean repeatedMutualDefection =
				n >= 2 &&
				oppHistory1[n - 1] == 1 && oppHistory2[n - 1] == 1 &&
				oppHistory1[n - 2] == 1 && oppHistory2[n - 2] == 1;

			boolean highSustainedDefection =
				rate1 > 0.55 || rate2 > 0.55 || recent1 >= 4 || recent2 >= 4;

			if (repeatedMutualDefection || highSustainedDefection) {
				grimMode = true;
				return 1;
			}

			// Temporary punishment mode for lighter offences
			if (punishmentTurns > 0) {
				punishmentTurns--;
				return 1;
			}

			// Mutual cooperation -> cooperate
			if (last1 == 0 && last2 == 0) {
				return 0;
			}

			// Single isolated defection from otherwise cooperative opponent -> forgive once
			boolean isolated1 = last1 == 1 && rate1 < 0.20 && recent1 == 1;
			boolean isolated2 = last2 == 1 && rate2 < 0.20 && recent2 == 1;

			if ((isolated1 && last2 == 0) || (isolated2 && last1 == 0)) {
				return 0;
			}

			// Both defected last round -> punish hard but not yet grim
			if (last1 == 1 && last2 == 1) {
				punishmentTurns = 2;
				return 1;
			}

			// One-sided recurring defection -> short punishment
			if ((last1 == 1 && recent1 >= 2) || (last2 == 1 && recent2 >= 2)) {
				punishmentTurns = 1;
				return 1;
			}

			// Very peaceful environment -> keep cooperating
			if (rate1 < 0.15 && rate2 < 0.15) {
				return 0;
			}

			// Default cautious response
			return 1;
		}
	}

	class AdaptivePlayerV5 extends Player {
		boolean grimMode = false;
		boolean usedForgiveness = false;

		int countDefects(int[] history, int n) {
			int count = 0;
			for (int i = 0; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int countRecentDefects(int[] history, int n, int window) {
			int count = 0;
			int start = Math.max(0, n - window);
			for (int i = start; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			if (grimMode) return 1;

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			int total1 = countDefects(oppHistory1, n);
			int total2 = countDefects(oppHistory2, n);

			int recent1 = countRecentDefects(oppHistory1, n, 5);
			int recent2 = countRecentDefects(oppHistory2, n, 5);

			double rate1 = (double) total1 / n;
			double rate2 = (double) total2 / n;

			// Peaceful environment
			if (last1 == 0 && last2 == 0) {
				return 0;
			}

			// Strong evidence of danger -> grim forever
			if ((last1 == 1 && last2 == 1) ||
				total1 >= 2 || total2 >= 2 ||
				recent1 >= 2 || recent2 >= 2 ||
				rate1 > 0.35 || rate2 > 0.35) {
				grimMode = true;
				return 1;
			}

			// Allow exactly one forgiveness for a single isolated slip
			boolean isolated1 = last1 == 1 && last2 == 0 && total1 == 1 && recent1 == 1 && rate1 < 0.20;
			boolean isolated2 = last2 == 1 && last1 == 0 && total2 == 1 && recent2 == 1 && rate2 < 0.20;

			if (!usedForgiveness && (isolated1 || isolated2)) {
				usedForgiveness = true;
				return 0;
			}

			// Otherwise escalate hard
			grimMode = true;
			return 1;
		}
	}

	class AdaptivePlayerV6 extends Player {
		boolean grimMode = false;
		boolean usedForgiveness = false;

		int countDefects(int[] history, int n) {
			int count = 0;
			for (int i = 0; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		int countRecentDefects(int[] history, int n, int window) {
			int count = 0;
			int start = Math.max(0, n - window);
			for (int i = start; i < n; i++) {
				if (history[i] == 1) count++;
			}
			return count;
		}

		boolean bothCooperatedConsecutively(int[] oppHistory1, int[] oppHistory2, int n, int streak) {
			if (n < streak) return false;
			for (int i = n - streak; i < n; i++) {
				if (oppHistory1[i] != 0 || oppHistory2[i] != 0) {
					return false;
				}
			}
			return true;
		}

		int selectAction(int n, int[] myHistory, int[] oppHistory1, int[] oppHistory2) {
			if (n == 0) return 0;

			int last1 = oppHistory1[n - 1];
			int last2 = oppHistory2[n - 1];

			int total1 = countDefects(oppHistory1, n);
			int total2 = countDefects(oppHistory2, n);

			int recent1 = countRecentDefects(oppHistory1, n, 5);
			int recent2 = countRecentDefects(oppHistory2, n, 5);

			double rate1 = (double) total1 / n;
			double rate2 = (double) total2 / n;

			// Grim mode with recovery condition:
			// only exit if BOTH opponents have cooperated for 3 straight rounds
			if (grimMode) {
				if (bothCooperatedConsecutively(oppHistory1, oppHistory2, n, 3)) {
					grimMode = false;
					return 0;
				}
				return 1;
			}

			// Peaceful environment
			if (last1 == 0 && last2 == 0) {
				return 0;
			}

			// Strong evidence of danger -> enter grim mode
			if ((last1 == 1 && last2 == 1) ||
				total1 >= 2 || total2 >= 2 ||
				recent1 >= 2 || recent2 >= 2 ||
				rate1 > 0.35 || rate2 > 0.35) {
				grimMode = true;
				return 1;
			}

			// Allow exactly one forgiveness for a single isolated slip
			boolean isolated1 = last1 == 1 && last2 == 0 && total1 == 1 && recent1 == 1 && rate1 < 0.20;
			boolean isolated2 = last2 == 1 && last1 == 0 && total2 == 1 && recent2 == 1 && rate2 < 0.20;

			if (!usedForgiveness && (isolated1 || isolated2)) {
				usedForgiveness = true;
				return 0;
			}

			// Otherwise escalate hard
			grimMode = true;
			return 1;
		}
	}

	/* In our tournament, each pair of strategies will play one match against each other. 
	 This procedure simulates a single match and returns the scores. */
	float[] scoresOfMatch(Player A, Player B, Player C, int rounds) {
		int[] HistoryA = new int[0], HistoryB = new int[0], HistoryC = new int[0];
		float ScoreA = 0, ScoreB = 0, ScoreC = 0;
		
		for (int i=0; i<rounds; i++) {
			int PlayA = A.selectAction(i, HistoryA, HistoryB, HistoryC);
			int PlayB = B.selectAction(i, HistoryB, HistoryC, HistoryA);
			int PlayC = C.selectAction(i, HistoryC, HistoryA, HistoryB);
			ScoreA = ScoreA + payoff[PlayA][PlayB][PlayC];
			ScoreB = ScoreB + payoff[PlayB][PlayC][PlayA];
			ScoreC = ScoreC + payoff[PlayC][PlayA][PlayB];
			HistoryA = extendIntArray(HistoryA, PlayA);
			HistoryB = extendIntArray(HistoryB, PlayB);
			HistoryC = extendIntArray(HistoryC, PlayC);
		}
		float[] result = {ScoreA/rounds, ScoreB/rounds, ScoreC/rounds};
		return result;
	}
	
//	This is a helper function needed by scoresOfMatch.
	int[] extendIntArray(int[] arr, int next) {
		int[] result = new int[arr.length+1];
		for (int i=0; i<arr.length; i++) {
			result[i] = arr[i];
		}
		result[result.length-1] = next;
		return result;
	}

	
	/* The procedure makePlayer is used to reset each of the Players 
	 (strategies) in between matches. When you add your own strategy,
	 you will need to add a new entry to makePlayer, and change numPlayers.*/
	
	int numPlayers = 18;
	Player makePlayer(int which) {
    switch (which) {
		case 0: return new NicePlayer();
		case 1: return new NastyPlayer();
		case 2: return new RandomPlayer();
		case 3: return new TolerantPlayer();
		case 4: return new FreakyPlayer();
		case 5: return new T4TPlayer();
		case 6: return new BalancedPlayer();
		case 7: return new BalancedPlayerV2();
		case 8: return new AdaptivePlayerV3();
		case 9: return new GrudgerPlayer();
		case 10: return new SoftGrudgerPlayer();
		case 11: return new AlternatorPlayer();
		case 12: return new ProbePlayer();
		case 13: return new MajorityRetaliatorPlayer();
		case 14: return new PavlovLikePlayer();
		case 15: return new AdaptivePlayerV4();
		case 16: return new AdaptivePlayerV5();
		case 17: return new AdaptivePlayerV6();
    }
    throw new RuntimeException("Bad argument passed to makePlayer");
}
	
	/* Finally, the remaining code actually runs the tournament. */
	
	// public static void main(String[] args) {
    // ThreePrisonersDilemma instance = new ThreePrisonersDilemma();

	// 	if (args.length > 0 && args[0].equalsIgnoreCase("batch")) {
	// 		int runs = 100;
	// 		if (args.length > 1) {
	// 			try {
	// 				runs = Integer.parseInt(args[1]);
	// 			} catch (NumberFormatException e) {
	// 				System.out.println("Invalid batch size. Using default of 100 runs.");
	// 			}
	// 		}
	// 		instance.runBatchEvaluation(runs);
	// 	} else {
	// 		instance.runTournament();
	// 	}
	// }	

	public static void main(String[] args) {
		ThreePrisonersDilemma instance = new ThreePrisonersDilemma();

		if (args.length > 0) {
			if (args[0].equalsIgnoreCase("batch")) {
				int runs = 100;
				if (args.length > 1) {
					try {
						runs = Integer.parseInt(args[1]);
					} catch (NumberFormatException e) {
						System.out.println("Invalid batch size. Using default of 100 runs.");
					}
				}
				instance.runBatchEvaluation(runs);
				return;
			}

			if (args[0].equalsIgnoreCase("elite")) {
				int runs = 1000;
				if (args.length > 1) {
					try {
						runs = Integer.parseInt(args[1]);
					} catch (NumberFormatException e) {
						System.out.println("Invalid batch size. Using default of 1000 runs.");
					}
				}

				int[] elitePool = {9, 10, 15, 8, 7};
				instance.runBatchEvaluationForPool(runs, elitePool, "Top Contenders");
				return;
			}
		}

		instance.runTournament();
	}
	
	boolean verbose = true; // set verbose = false if you get too much text output
	
	int[] sortIndicesDescending(float[] values) {
    int[] sortedOrder = new int[values.length];

    for (int i = 0; i < values.length; i++) {
        int j = i - 1;
        for (; j >= 0; j--) {
            if (values[i] > values[sortedOrder[j]]) {
                sortedOrder[j + 1] = sortedOrder[j];
            } else {
                break;
            }
        }
        sortedOrder[j + 1] = i;
    }

    return sortedOrder;
}
	TournamentResult runTournament() {
		float[] totalScore = new float[numPlayers];

		for (int i = 0; i < numPlayers; i++) {
			for (int j = i; j < numPlayers; j++) {
				for (int k = j; k < numPlayers; k++) {

					Player A = makePlayer(i);
					Player B = makePlayer(j);
					Player C = makePlayer(k);

					int rounds = 90 + (int) Math.rint(20 * Math.random());
					float[] matchResults = scoresOfMatch(A, B, C, rounds);

					totalScore[i] = totalScore[i] + matchResults[0];
					totalScore[j] = totalScore[j] + matchResults[1];
					totalScore[k] = totalScore[k] + matchResults[2];

					if (verbose) {
						System.out.println(
							A.name() + " scored " + matchResults[0] +
							" points, " + B.name() + " scored " + matchResults[1] +
							" points, and " + C.name() + " scored " + matchResults[2] + " points."
						);
					}
				}
			}
		}

		int[] sortedOrder = sortIndicesDescending(totalScore);

		if (verbose) {
			System.out.println();
			System.out.println("Tournament Results");
			for (int i = 0; i < numPlayers; i++) {
				System.out.println(makePlayer(sortedOrder[i]).name() + ": "
					+ totalScore[sortedOrder[i]] + " points.");
			}
		}

		return new TournamentResult(totalScore, sortedOrder);
	}

	TournamentResult runTournamentForPool(int[] pool) {
		float[] totalScore = new float[pool.length];

		for (int a = 0; a < pool.length; a++) {
			for (int b = a; b < pool.length; b++) {
				for (int c = b; c < pool.length; c++) {

					Player A = makePlayer(pool[a]);
					Player B = makePlayer(pool[b]);
					Player C = makePlayer(pool[c]);

					int rounds = 90 + (int) Math.rint(20 * Math.random());
					float[] matchResults = scoresOfMatch(A, B, C, rounds);

					totalScore[a] += matchResults[0];
					totalScore[b] += matchResults[1];
					totalScore[c] += matchResults[2];

					if (verbose) {
						System.out.println(
							A.name() + " scored " + matchResults[0] +
							" points, " + B.name() + " scored " + matchResults[1] +
							" points, and " + C.name() + " scored " + matchResults[2] + " points."
						);
					}
				}
			}
		}

		int[] sortedOrder = sortIndicesDescending(totalScore);

		if (verbose) {
			System.out.println();
			System.out.println("Pool Tournament Results");
			for (int i = 0; i < pool.length; i++) {
				int idx = sortedOrder[i];
				System.out.println(makePlayer(pool[idx]).name() + ": " + totalScore[idx] + " points.");
			}
		}

		return new TournamentResult(totalScore, sortedOrder);
	}

	void runBatchEvaluation(int numTournaments) {
		boolean originalVerbose = verbose;
		verbose = false;

		float[] cumulativeScores = new float[numPlayers];
		float[] cumulativeRanks = new float[numPlayers];
		int[] firstPlaceCounts = new int[numPlayers];

		for (int t = 0; t < numTournaments; t++) {
			TournamentResult result = runTournament();

			for (int i = 0; i < numPlayers; i++) {
				cumulativeScores[i] += result.totalScore[i];
			}

			for (int position = 0; position < numPlayers; position++) {
				int playerIndex = result.sortedOrder[position];
				cumulativeRanks[playerIndex] += (position + 1);

				if (position == 0) {
					firstPlaceCounts[playerIndex]++;
				}
			}
		}

		verbose = originalVerbose;

		float[] averageScores = new float[numPlayers];
		float[] averageRanks = new float[numPlayers];

		for (int i = 0; i < numPlayers; i++) {
			averageScores[i] = cumulativeScores[i] / numTournaments;
			averageRanks[i] = cumulativeRanks[i] / numTournaments;
		}

		int[] finalOrder = sortIndicesDescending(averageScores);

		System.out.println("Batch Evaluation Results (" + numTournaments + " tournaments)");
		for (int pos = 0; pos < numPlayers; pos++) {
			int i = finalOrder[pos];
			System.out.printf(
				"%d. %s | avg score = %.4f | avg rank = %.2f | first-place finishes = %d%n",
				pos + 1,
				makePlayer(i).name(),
				averageScores[i],
				averageRanks[i],
				firstPlaceCounts[i]
			);
		}
	}
	void runBatchEvaluationForPool(int numTournaments, int[] pool, String poolName) {
		boolean originalVerbose = verbose;
		verbose = false;

		float[] cumulativeScores = new float[pool.length];
		float[] cumulativeRanks = new float[pool.length];
		int[] firstPlaceCounts = new int[pool.length];

		for (int t = 0; t < numTournaments; t++) {
			TournamentResult result = runTournamentForPool(pool);

			for (int i = 0; i < pool.length; i++) {
				cumulativeScores[i] += result.totalScore[i];
			}

			for (int position = 0; position < pool.length; position++) {
				int playerIndexInPool = result.sortedOrder[position];
				cumulativeRanks[playerIndexInPool] += (position + 1);

				if (position == 0) {
					firstPlaceCounts[playerIndexInPool]++;
				}
			}
		}

		verbose = originalVerbose;

		float[] averageScores = new float[pool.length];
		float[] averageRanks = new float[pool.length];

		for (int i = 0; i < pool.length; i++) {
			averageScores[i] = cumulativeScores[i] / numTournaments;
			averageRanks[i] = cumulativeRanks[i] / numTournaments;
		}

		int[] finalOrder = sortIndicesDescending(averageScores);

		System.out.println("Focused Pool Results: " + poolName + " (" + numTournaments + " tournaments)");
		for (int pos = 0; pos < pool.length; pos++) {
			int idx = finalOrder[pos];
			System.out.printf(
				"%d. %s | avg score = %.4f | avg rank = %.2f | first-place finishes = %d%n",
				pos + 1,
				makePlayer(pool[idx]).name(),
				averageScores[idx],
				averageRanks[idx],
				firstPlaceCounts[idx]
			);
		}
	}
} // end of class PrisonersDilemma

