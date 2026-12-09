class Solution {
    public int numberOfMatches(int n) {
        int temp=n;
        int adv=0;
        int match=0;
        while(temp!=1)
        {
            if(temp%2==0)
            {
                adv =temp/2;
                match+=temp/2;
                temp = adv;
            }
            else
            {
                adv =temp/2+1;
                match+=temp/2;
                temp =adv;



            }
        }
   return match;
    }
}