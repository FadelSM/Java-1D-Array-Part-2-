import java.util.*;

public class Solution {

    public static boolean canWin(int leap, int[] game) {
        return canWinFromPosition(0, leap, game);
    }

    private static boolean canWinFromPosition(int i, int leap, int[] game) {
        // Base cases
        if (i >= game.length) {
            return true; // jumped/walked off the end
        }
        if (i < 0 || game[i] == 1) {
            return false; // out of bounds or blocked
        }

        // Mark this cell as visited
        game[i] = 1;

        // Try all possible moves
        return canWinFromPosition(i + leap, leap, game)  // jump forward
                || canWinFromPosition(i + 1, leap, game) // walk forward
                || canWinFromPosition(i - 1, leap, game); // walk backward
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int q = scan.nextInt();
        while (q-- > 0) {
            int n = scan.nextInt();
            int leap = scan.nextInt();

            int[] game = new int[n];
            for (int i = 0; i < n; i++) {
                game[i] = scan.nextInt();
            }

            System.out.println((canWin(leap, game)) ? "YES" : "NO");
        }
        scan.close();
    }
}
