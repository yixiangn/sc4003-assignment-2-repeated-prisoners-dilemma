public class NgYiXiangPlayer extends Player {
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

        // Peaceful environment: continue cooperating
        if (last1 == 0 && last2 == 0) {
            return 0;
        }

        // Strong evidence of danger: switch to grim mode permanently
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