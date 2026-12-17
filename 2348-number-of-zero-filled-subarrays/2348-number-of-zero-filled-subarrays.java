class Solution {
    public long zeroFilledSubarray(int[] nums) {
        
        int n = nums.length;
        long count = 0;
        int curr = 0;

        for(int i = 0; i < n; i++){
            if(nums[i] == 0){
                curr++;
                count = count + (long) curr;
            }else {
                curr = 0;
            }
        }

        return count;
    }
}