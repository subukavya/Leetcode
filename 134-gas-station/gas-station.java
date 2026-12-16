class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int total=0,start=0,rem=0;
        int n=gas.length;
        for(int i=0;i<n;i++){
            total+=gas[i]-cost[i];
            rem=rem+gas[i]-cost[i];
            if(rem<0)
            {start=i+1;
            rem=0;}
            }
            return total>=0?start:-1;
    

    }
}