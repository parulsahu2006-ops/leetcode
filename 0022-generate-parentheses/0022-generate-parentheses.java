
import java.util.*;

class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        backtrack(result, "", 0, 0, n);
        return result;
    }

    public void backtrack(List<String> result, String s,
                          int open, int close, int n) {

        // Base condition
        if (s.length() == 2 * n) {
            result.add(s);
            return;
        }

        // Add opening bracket
        if (open < n) {
            backtrack(result, s + "(", open + 1, close, n);
        }

        // Add closing bracket
        if (close < open) {
            backtrack(result, s + ")", open, close + 1, n);
        }
    }
}
