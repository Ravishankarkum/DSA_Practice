class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        int temp=x;
        while(temp<70 && t>=fastRate){
            t=t-fastRate;
            temp++;    
        }
        while(temp>=70 && t>=slowRate){
            t=t-slowRate;
            temp++;    
        }
    if(temp>100){
        return 100;
    }
        return temp;
    }
}