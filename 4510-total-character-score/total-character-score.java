class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int[] c=new int[26];
        int count=0;
        for(int i=0;i<chars.length();i++)
        c[chars.charAt(i)-'a']=limits[i];
        for(int i=0;i<word.length();i++)
        {
            int idx=word.charAt(i)-'a';
            if(c[idx]>0){
                count++;
                c[idx]--;
            }
        }
        return count;
    }
}