class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int size=nums.length;
        int maxValues[]=new int[size-k+1];
        Deque<Integer> dq = new ArrayDeque<>();  //for Monotonic decre.
        int pass=0;

        for(int index=0;index<size;++index){

            if(!dq.isEmpty() && dq.peekFirst()<=index-k){
                dq.pollFirst();
            }
            while(!dq.isEmpty() && nums[dq.peekLast()]<=nums[index]){
                dq.pollLast();
            }

            dq.offerLast(index);

            if(index>=k-1){
                maxValues[pass++]=nums[dq.peekFirst()];
            }
        }
        return maxValues;
    }
}