class Solution {
    public boolean canAliceWin(int n) {
        boolean ha=false;;
        int temp =n;
        int capa =10;
        int counter=2;
        while(temp>=capa)
        {
            if(counter%2==0)
            {
                ha=true;
                counter++;
                temp = temp-capa;
                capa--;
            }
            else
            {
                ha=false;
                counter++;
                temp = temp-capa;
                capa--; 
            }
    
        }
        return ha;
    }

}