class Solution {
    public void moveZeroes(int[] nums) {
        int writeIndex=0;
        for(int readIndex=0;readIndex<nums.length;++readIndex){
            if(nums[readIndex]!=0){
                nums[writeIndex]=nums[readIndex];
                ++writeIndex;
            }
        }
        for(int index=writeIndex;index<nums.length;++index){
            nums[index]=0;
        }
    }
}