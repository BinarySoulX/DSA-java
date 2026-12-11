class Solution:
    def threeSum(self, nums: list[int]) -> list[list[int]]:
        triplets_0Sum=[]
        nums.sort()
        for index in range(len(nums)):
            if(index!=0 and nums[index]==nums[index-1]):
                continue
            leftTracker=index+1
            rightTracker=len(nums)-1
            while(leftTracker<rightTracker):
                totalSum=nums[index]+nums[leftTracker]+nums[rightTracker]

                if(totalSum<0):
                    leftTracker+=1
                elif(totalSum>0):
                    rightTracker-=1
                else:
                    triplets_0Sum.append(
                        [ nums[index],nums[leftTracker],nums[rightTracker] ]
                        )
                    leftTracker+=1
                    while(leftTracker<rightTracker and nums[leftTracker]==nums[leftTracker-1]):
                        leftTracker+=1
        return triplets_0Sum