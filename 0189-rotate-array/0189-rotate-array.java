class Solution { //Pattern: Reversal Algo.

    private static void reverse(int nums[],int start,int end){
        while(start<end){
            nums[start]=nums[start]^nums[end];
            nums[end]=nums[end]^nums[start];
            nums[start]=nums[start]^nums[end];
            ++start;--end;
        }
    }
    public void rotate(int[] nums, int k) {
        if(k%nums.length==0){return;}
        k=k%nums.length;
        reverse(nums,0,nums.length-1);
        reverse(nums,0,k-1);
        reverse(nums,k,nums.length-1);
    }
}