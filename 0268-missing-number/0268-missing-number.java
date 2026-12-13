class Solution {
    public int missingNumber(int[] nums) {  //Math
        int n=nums.length;
        int sum=0;
        for(int num: nums){
            sum+=num;
        }
        int gaussSum=n*(n+1)/2;
        int result=gaussSum-sum;
        return result;
    }
}