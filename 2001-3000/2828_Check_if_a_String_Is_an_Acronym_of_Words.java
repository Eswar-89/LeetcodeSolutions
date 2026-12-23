import java.util.*;

class Solution {
    public boolean isAcronym(List<String> words, String s) {
        int n = words.size();
        StringBuilder t = new StringBuilder();
        for (int i = 0; i < n; i++) {
            t.append(words.get(i).charAt(0));
        }
        return t.toString().equals(s);
    }
}