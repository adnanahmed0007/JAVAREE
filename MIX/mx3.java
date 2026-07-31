package MIX;

public class mx3 {

    public int factorial(int n) {
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);

    }

    int dp[] = new int[10001];
    {
        for (int i = 0; i < dp.length; i++) {
            dp[i] = -1;
        }
    }

    public int fibonaci(int n) {

        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        if (dp[n] != -1) {
            return dp[n];
        }
        dp[n] = fibonaci(n - 1) + fibonaci(n - 2);
        return dp[n];
    }

    public int power(int x,int n){
        if(n==0)
        {
            return 1;
        }
        int half=power(x,n/2);
        if(n%2==0)
        {
           return half*half;
        }
        else{
            return x*half*ha  
        }
    }

}

class mabseee {
    public static void main(String[] args) {
        mx3 hje = new mx3();
        int n = 6;
        int k = hje.factorial(n);
        System.out.println(hje.fibonaci(8));
        System.out.println(k);

    }
}