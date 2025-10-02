package dataStructure.levenshteinDistance;

public class LevenshteinDistance {

    public static int computeLevenshteinDistance(String s1, String s2) {
        int[][] dp = new int[s1.length() + 1][s2.length() + 1];

        for (int i = 0; i <= s1.length(); i++) {
            for (int j = 0; j <= s2.length(); j++) {
                if (i == 0) {
                    dp[i][j] = j; // Minimum j operations (insertions)
                } else if (j == 0) {
                    dp[i][j] = i; // Minimum i operations (deletions)
                } else if (s1.charAt(i - 1) == s2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1]; // No change needed
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], // Substitution
                            Math.min(dp[i - 1][j],    // Deletion
                                     dp[i][j - 1]));  // Insertion
                }
            }
        }

        return dp[s1.length()][s2.length()];
    }

    public static void main(String[] args) {
        String name1 = "DOG";
        String name2 = "BOGI";

        int distance = computeLevenshteinDistance(name1, name2);
        System.out.println("Levenshtein Distance between '" + name1 + "' and '" + name2 + "' is: " + distance);
    }
}

