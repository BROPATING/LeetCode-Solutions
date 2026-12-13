class Solution {
    public int triangleNumber(int[] nums) {
        Arrays.sort(nums);
        int len = nums.length;
        if(len < 3) return 0;
        int count = 0;
        for(int c=len-1; c>=2; c--){
            int a = 0;
            int b = c - 1;
            while(a < b){
                if(nums[a] + nums[b] > nums[c]) {
                    count += b - a;
                    b--;
                } else a++;
            }
        }
        return count;
    }
}