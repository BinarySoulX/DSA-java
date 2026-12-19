class Solution {
    public List<Integer> findLonely(int[] nums) {
        Map<Integer, Integer> checkNumbers = new HashMap<>(); //ele, freq
        List<Integer> lonelyNumbers = new ArrayList<>();
        
        for (int num : nums) {
            checkNumbers.put(num, checkNumbers.getOrDefault(num, 0) + 1);
        }
        
        for (int candidate : nums) {
            if (checkNumbers.get(candidate) == 1 
                && !checkNumbers.containsKey(candidate - 1) 
                && !checkNumbers.containsKey(candidate + 1)) {
                lonelyNumbers.add(candidate);
            }
        }
        return lonelyNumbers;
    }
}
