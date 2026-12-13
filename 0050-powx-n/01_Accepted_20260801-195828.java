class Solution {
    public double myPow(double x, int n) {
        double temp=1;
        if(n==0){
            return 1;
        }
        if(n%2==0){
            temp=myPow(x, n/2);
            return temp*temp;
        }else{
            if(n>0){
                temp=myPow(x, n/2);
                return temp*temp*x;
            }else{
                n=-1*n;
                if(n%2==0){
                    temp=myPow(x, n/2);
                    return 1/(temp*temp);
                }else{
                    temp=myPow(x, n/2);
                    return 1/(temp*temp*x);
                }
            }
        }
    }
}