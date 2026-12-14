class Solution {
    public String baseNeg2(int n) {
        StringBuilder s=new StringBuilder();
        if(n==0)
        return "0";
        while(n!=0){
        int rem=n%-2;
        n/=-2;
        if(rem<0)
        {
            rem=rem+2;
            n++;
        }
        s.append(rem);
        }
        return s.reverse().toString();
    }
}