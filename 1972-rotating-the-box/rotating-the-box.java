class Solution {
    public char[][] rotateTheBox(char[][] box) {
        int r=box.length;
        int c=box[0].length;
        char[][] res=new char[c][r];
        for(int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                res[j][r-1-i]=box[i][j];
            }
        }
        for(int j=0;j<r;j++)
        {   int lowest=c-1;
            for(int i=c-1;i>=0;i--){
                if(res[i][j]=='*')
                lowest=i-1;
                else if(res[i][j]=='#')
                {   if(lowest!=i){
                    res[lowest][j]='#';
                    res[i][j]='.';}
                    lowest--;
                }
            }
        }
        return res;
    }
}