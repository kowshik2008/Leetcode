class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int x) {
       int d=0;
       int n=x;
       int sum=0;
       while(n!=0){
        d=n%10;
        sum+=d;
        n=n/10;
       } 
       if(x%sum==0)
       return sum;
       return -1;
    }
}