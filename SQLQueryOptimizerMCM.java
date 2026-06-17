import java.util.*;

public class SQLQueryOptimizerMCM {

    static int[][] cost;
    static int[][] split;

    public static void matrixChainOrder(int[] dimensions, int n) {

        cost = new int[n][n];
        split = new int[n][n];

        for (int i = 1; i < n; i++) {
            cost[i][i] = 0;
        }

        for (int len = 2; len < n; len++) {

            for (int i = 1; i < n - len + 1; i++) {

                int j = i + len - 1;
                cost[i][j] = Integer.MAX_VALUE;

                for (int k = i; k < j; k++) {

                    int currentCost =
                            cost[i][k]
                            + cost[k + 1][j]
                            + dimensions[i - 1] * dimensions[k] * dimensions[j];

                    if (currentCost < cost[i][j]) {
                        cost[i][j] = currentCost;
                        split[i][j] = k;
                    }
                }
            }
        }
    }

    public static void printOptimalOrder(int i, int j) {

        if (i == j) {
            System.out.print("T" + i);
            return;
        }

        System.out.print("(");

        printOptimalOrder(i, split[i][j]);

        System.out.print(" JOIN ");

        printOptimalOrder(split[i][j] + 1, j);

        System.out.print(")");
    }

    public static void displayCostTable(int n) {

        System.out.println("\\nDP Cost Table:");

        for (int i = 1; i < n; i++) {

            for (int j = 1; j < n; j++) {

                if (j < i)
                    System.out.print("-\\t");
                else
                    System.out.print(cost[i][j] + "\\t");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        int[] dimensions = {10, 30, 5, 60, 20};

        int n = dimensions.length;

        matrixChainOrder(dimensions, n);

        System.out.println("Minimum Join Cost = "
                + cost[1][n - 1]);

        System.out.print("Optimal Join Order = ");
        printOptimalOrder(1, n - 1);

        System.out.println();

        displayCostTable(n);
    }
}
