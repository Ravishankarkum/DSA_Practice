class Solution {
    public int digitsum(int n){
    int sum=0;
        while(n!=0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
    public long countPairs(int[] nums, int d) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int n=nums.length;
        long c=0;
        for(int j=0;j<n;j++){
            int i=j-Math.max(d,1);
            if(i>=0){
            int sum=digitsum(nums[i]);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        int currsum=digitsum(nums[j]);
        c+=map.getOrDefault(currsum,0);
        }
        return c;

    }
}