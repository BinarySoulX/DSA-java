class Solution {  //Pattern: Greedy
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs,(a,b)->Integer.compare(a[1],b[1]));
        int chainLength=1;
        int lastPair_length=pairs[0][1];
        for(int pass=1;pass<pairs.length;++pass){
            if(lastPair_length<pairs[pass][0]){
                ++chainLength;
                lastPair_length=pairs[pass][1];
            }
        }
        return chainLength;
    }
}