class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> seen=new HashMap<>(); //num,idx

        for(int currentIndex=0;currentIndex<nums.length;++currentIndex){
            int currentNumber=nums[currentIndex];
            int complement=target-currentNumber;

            if(seen.containsKey(complement)){
                return new int[] {seen.get(complement),currentIndex};
            }
            seen.put(currentNumber,currentIndex);
        }
        return new int[] {};
    }
}