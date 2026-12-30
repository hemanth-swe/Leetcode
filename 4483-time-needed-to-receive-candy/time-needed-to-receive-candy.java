class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int a=numAdults;
        int c=numChildren;
        int time=0;
        while(true)
        {
            int at=Math.min(a,4);
            a-=at;
            int extra=4-at;
            int cc=8+extra;
            int bob=c+1;
            if(cc>=bob)return time;
            c-=cc;
            time+=5;
        }
    }
}