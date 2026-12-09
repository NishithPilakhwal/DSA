class Solution {
    public int subtractProductAndSum(int n) {
        int sum=0;
        long prod=1;
        int temp=n;
        while(temp!=0)
        {
            int rem =temp%10;
            sum +=rem;
            prod *=rem;
            temp =temp/10;
        }
        return (int)(prod -(long)sum);
    }
}