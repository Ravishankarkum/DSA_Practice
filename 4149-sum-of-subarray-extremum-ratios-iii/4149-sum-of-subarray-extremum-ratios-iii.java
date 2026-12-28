class Solution {
    public long extremumRatioSum(int[] nums) {
        int  n=nums.length;
        long c=1;
        long sum=0;
        for(int i=1;i<n;i++){
            if(nums[i]==nums[i-1]){
                c++;
            }
            else{
                sum+=c*(c+1)/2;
                c=1;
            }
        }
        sum+=c*(c+1)/2;
        return sum;
    }
}