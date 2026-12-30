class Solution {
    public boolean queryString(String s, int n) {
        int maxLen = Integer.toBinaryString(n).length();
        Set<Integer> seen = new HashSet<>();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') continue;
            int val = 0;
            for (int j = i; j < s.length() && (j - i + 1) <= maxLen; j++) {
                val = (val << 1) | (s.charAt(j) - '0');
                if (val <= n) {
                    seen.add(val);
                }
            }
        }

        return seen.size() == n;
    }
}