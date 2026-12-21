class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        int len = nums.length;
        int prod = 1;
        int left = 0;
        int count = 0;
        for(int i=0; i<nums.length; i++){
            prod *= nums[i];
            while(prod >= k && left <= i){
                prod /= nums[left];
                left++;
            }
            count += i - left + 1;
        }
        return count;
    }
}