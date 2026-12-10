class Solution {
    private int atmost(int[] nums,int k){
        int left = 0;
        int cnt = 0;
        int len = 0;
        for(int r = 0;r<nums.length;r++){
            if(nums[r] % 2 != 0){
                len++;
            }
            while(len > k){
                if(nums[left] % 2 != 0){
                    len--;
                }
                left++;
            }
            cnt+= r - left + 1;
        }
        return cnt;
    }
    public int numberOfSubarrays(int[] nums,int k){
        return atmost(nums,k) - atmost(nums, k - 1);
    }
}