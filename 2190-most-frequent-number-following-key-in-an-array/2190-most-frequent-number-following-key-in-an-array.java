class Solution {
    public int mostFrequent(int[] nums, int key) {
        int mostFrequentTarget=-1;
        int freq[]=new int[1001];
        for(int index=0;index<nums.length;++index){
            if(nums[index]==key && index!=nums.length-1){
                freq[nums[index+1]]++;
            }
        }
        int maxFreq=0;
        for(int occurence=0;occurence<1001;++occurence){
            if(maxFreq<freq[occurence]){
                mostFrequentTarget=occurence;
                maxFreq=freq[occurence];
            }
        }
        return mostFrequentTarget;
    }
}