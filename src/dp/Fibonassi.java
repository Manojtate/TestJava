package dp;

import java.util.Arrays;

public class Fibonassi {

    public static void main() {

        int n=8;
//        int ans = fibonassiUsingRecurssion(n);
//        System.out.println(ans);

//          int dp[]= new int[n+1];
//          Arrays.fill(dp, -1);
//          int ans= fiboUsingMemoration(n, dp);
//          System.out.println(ans);

          // tabulationWithExtraSpec(n);
           fibonassiWithWithoutSpeace(n);
    }

    private static void fibonassiWithWithoutSpeace(int n) {

        if(n == 1)  System.out.println(1);
        if(n == 0) System.out.println(0);
        int prev2=0;
        int prev1=1;
        int curr=0;

        for(int i=2;i<=n;i++)
        {
            curr = prev1 +prev2;

            prev2 = prev1;
            prev1= curr;
        }

        System.out.println(curr);
    }

    private static void tabulationWithExtraSpec(int n) {

        int dp[]= new int[n+1];
        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<=n;i++)
        {
                dp[i]= dp[i-1]+dp[i-2];
        }

        System.out.println(dp[n]);
    }

    private static int fibonassiUsingRecurssion(int n) {

          if(n <= 1) return n;
          //OR
          // if(n == 0) return 0;
          // if(n == 1) return 1;
          return fibonassiUsingRecurssion(n-1)+  fibonassiUsingRecurssion(n-2);
    }

    private  static  int fiboUsingMemoration(int n, int dp[])
    {
              if(n<=1) return n;
              if(dp[n] != -1) return dp[n];
              return dp[n] = fiboUsingMemoration(n-1, dp)+  fiboUsingMemoration(n-2, dp);
    }
}
