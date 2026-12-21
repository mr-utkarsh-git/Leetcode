
import java.util.*;

class Solution {
    private Set<String> visited;

    public boolean possiblyEquals(String s1, String s2) {
        visited = new HashSet<>();
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int p = i; p < s1.length() &&
                 p < i + 3 && Character.isDigit(s1.charAt(p)); p++) {

                num = num * 10 + (s1.charAt(p) - '0');

                if (dfs(s1, s2, p + 1, j, diff + num)) {
                    return true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int p = j; p < s2.length() &&
                 p < j + 3 && Character.isDigit(s2.charAt(p)); p++) {

                num = num * 10 + (s2.charAt(p) - '0');

                if (dfs(s1, s2, i, p + 1, diff - num)) {
                    return true;
                }
            }
        }

        if (diff > 0 && j < s2.length() &&
            Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1)) {
                return true;
            }
        }

        if (diff < 0 && i < s1.length() &&
            Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1)) {
                return true;
            }
        }

        if (diff == 0 && i < s1.length() && j < s2.length() &&
            Character.isLetter(s1.charAt(i)) &&
            s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0)) {
                return true;
            }
        }

        return false;
    }
}
