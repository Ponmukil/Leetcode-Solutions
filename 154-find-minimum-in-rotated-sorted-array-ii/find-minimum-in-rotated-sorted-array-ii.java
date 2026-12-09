class Solution {
    public int findMin(int[] nums) {
        int min = Integer.MAX_VALUE;
        int low = 0, high = nums.length-1;
        if(nums.length <= 1) return nums[0];
        
        while(low <=  high){
            int mid = (low+high)/2;
            if(nums[low] == nums[mid] && nums[mid] == nums[high]){
                min = Integer.min(min, nums[low]);
                low++;
                high--;
                continue;
            }
            if(nums[low] <= nums[mid]){
                min = Integer.min(min,nums[low]);
                low = mid+1;
            }
            else{
                min = Integer.min(min,nums[mid]);
                high = mid-1;
    
            }
        }
        return min;
    }
}