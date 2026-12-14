class Solution {
    public long interchangeableRectangles(int[][] r) {
      Map<String,Long> map=new HashMap<>();
      long count=0;
      for(int i=0;i<r.length;i++){
        int w=r[i][0];
        int h=r[i][1];
        int gcd=gcd(w,h);
        w=w/gcd;
        h=h/gcd;
        String key=w +":"+ h;
        long freq=map.getOrDefault(key,0L);
        count+=freq;
        map.put(key,freq+1);
      }
       return count;
    }
    public int gcd(int a,int b){
        while(b!=0){
            int temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}