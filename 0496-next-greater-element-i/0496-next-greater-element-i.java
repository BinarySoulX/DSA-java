class Solution { //type: Monotonic Stack
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int nextGreater[]=new int[nums1.length];
        Stack<Integer> stack=new Stack<>();
        Map<Integer,Integer> map=new HashMap<>();  // ele,nextGreater_eleOfIt

        for(int index=nums2.length-1;index>=0;--index){
            int curr=nums2[index];
            int next_ele=0;
            while(!stack.isEmpty() && curr>nums2[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                next_ele=-1;
            }
            else{
                next_ele=nums2[stack.peek()];
            }

            stack.push(index);
            map.put(curr,next_ele);
        }
        
        for(int index=0;index<nums1.length;++index){
            nextGreater[index]=map.get(nums1[index]);
        }
        return nextGreater;
    }
}