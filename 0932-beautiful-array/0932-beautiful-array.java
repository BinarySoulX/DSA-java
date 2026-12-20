class Solution { //Pattern: Math(pure Pattern recognition)
    public int[] beautifulArray(int n) {
        List<Integer> res = new ArrayList<>();
        res.add(1);

        while (res.size() < n) {
            List<Integer> next = new ArrayList<>();

            for (int el : res) {     // Odd elements: 2 * el - 1
                int odd = 2 * el - 1;
                if (odd <= n) {
                    next.add(odd);
                }
            }

            for (int el : res) {     // Even elements: 2 * el
                int even = 2 * el;
                if (even <= n) {
                    next.add(even);
                }
            }
            res = next;
        }
        
        int[] ans = new int[n];
        for (int i = 0; i < n; i++) {
            ans[i] = res.get(i);
        }
        return ans;
    }
}