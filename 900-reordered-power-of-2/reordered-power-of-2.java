class Solution {
    public boolean reorderedPowerOf2(int n) {
        int[] original=countdigit(n);
        for(int i=0;i<31;i++){
            int power=1<<i;
            if(Arrays.equals(original,countdigit(power))){
                return true;
            }
        }
        return false;
    }
    public int[] countdigit(int a){
        int arr[]=new int[10];
        while(a!=0){
            int digit=a%10;
            arr[digit]++;
            a/=10;
        }
        return arr;
    }
}