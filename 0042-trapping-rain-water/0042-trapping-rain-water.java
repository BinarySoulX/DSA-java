class Solution {  //Pattern: Stack(type: Monotonic)
    public int trap(int[] height) {
        int n=height.length;
        int leftMax[]=new int[n];
        int rightMax[]=new int[n];
        Stack<Integer> stack=new Stack<>(); //previously absolute max of all compared

        for(int index=0;index<n;++index){
            while( !stack.isEmpty() && height[index]>=height[stack.peek()] ){
                stack.pop();
            }
            leftMax[index]=(stack.isEmpty())?0:height[stack.firstElement()]; //[[[[[[
            stack.push(index);
        }

        stack.clear();

        for(int index=n-1;index>=0;--index){
            while( !stack.isEmpty() && height[index]>height[stack.peek()] ){
                stack.pop();
            }
            rightMax[index]=(stack.isEmpty())?0:height[stack.firstElement()];
            stack.push(index);
        }

        long totalWater = 0; // may overflow
        for (int index = 0; index < n; ++index) {
            long level = Math.min(leftMax[index], rightMax[index]);
            if (level > height[index]) {
                totalWater += level - height[index];
            }
        }
        return (int) totalWater;
    }
}