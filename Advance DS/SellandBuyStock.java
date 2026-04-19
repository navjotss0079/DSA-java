import java.util.Arrays;
public class SellandBuyStock {
    public static int maxProfit(int[] prices) {
        int n=prices.length;
        int dp[][]=new int[n][2];
        for(int r[]:dp) Arrays.fill(r,-1);
        return solve(dp,prices,n,0,1);
    }
    public static int solve(int dp[][],int prices[],int n,int i,int buy){
        if(i>=n ) return 0;
        if(dp[i][buy]!=-1) return dp[i][buy];
        if(buy==1){
            return dp[i][buy]=Math.max(solve(dp,prices,n,i+1,0)-prices[i],solve(dp,prices,n,i+1,1));
        }
            return dp[i][buy]=Math.max(solve(dp,prices,n,i+2,1)+prices[i],solve(dp,prices,n,i+1,0));
    
    }
    public static void main(String[] args) {
        int[] prices = {1, 2, 3, 0, 2};
        int result = maxProfit(prices);
        System.out.println("Maximum profit: " + result);
    }
}
