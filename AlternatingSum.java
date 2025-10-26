class Solution {
    public int alternatingSum(int[] nums) {
        int se=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            if(i%2==0)
                se=se+nums[i];
            else
                se=se-nums[i];
        }
        return se;
    }
}
