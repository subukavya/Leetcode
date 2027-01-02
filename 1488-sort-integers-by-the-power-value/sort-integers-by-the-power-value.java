class Solution {
    public int power(int n){
            int step=0;
            while(n!=1){
                if(n%2==0)
                n/=2;
                else if(n%2!=0){
                    n=n*3+1;
                }
                step++;
            }
            return step;
        }
    public int getKth(int lo, int hi, int k) {
        Integer[] arr=new Integer[hi-lo+1];
        for(int i=0;i<arr.length;i++)
        arr[i]=lo+i;
        Arrays.sort(arr,(a,b)->{
            int p1=power(a);
            int p2=power(b);
            if(p1!=p2)
            return p1-p2;
            else
            return a-b;
        });
        return arr[k-1];
    }
}