class Solution {
    public int knapSack(int val[], int wt[], int W) {
        int n=val.length;
        int[][] dp=new int[n][W+1];
        for(int i=0;i<n;i++){
                Arrays.fill(dp[i],-1);
        }
        // return func(wt,val,n,W,n-1);
        // return mem(wt,val,n,W,n-1,dp);
        // return tab(wt,val,n,W);
        return space(wt,val,n,W);
    }
    
    public int func(int[] wt, int[] val, int n, int W,int ind){
            if(ind==0){
                return ((W/wt[0])*val[0]);
            }
            int nottake=func(wt,val,n,W,ind-1);
            int take=Integer.MIN_VALUE;
            if(W>=wt[ind]){
                take=val[ind]+func(wt,val,n,W-wt[ind],ind);
            }
            return Math.max(take,nottake);
        }

        public int mem(int[] wt, int[] val, int n, int W,int ind,int[][] dp){
            if(ind==0){
                return ((W/wt[0])*val[0]);
            }
            if(dp[ind][W]!=-1) return dp[ind][W];
            int nottake=mem(wt,val,n,W,ind-1,dp);
            int take=Integer.MIN_VALUE;
            if(W>=wt[ind]){
                take=val[ind]+mem(wt,val,n,W-wt[ind],ind,dp);
            }
            dp[ind][W]=Math.max(take,nottake);
            return dp[ind][W];
        }

        public int tab(int[] wt, int[] val, int n, int W){
            int[][] dp=new int[n][W+1];
            for(int i=0;i<n;i++){
                Arrays.fill(dp[i],0);
            }
            for(int j=0;j<=W;j++){
                dp[0][j]=((j/wt[0])*val[0]);
            }
            for(int i=1;i<n;i++){
                for(int j=0;j<=W;j++){
                    int nottake=dp[i-1][j];
                    int take=Integer.MIN_VALUE;
                    if(j>=wt[i]){
                        take=val[i]+dp[i][j-wt[i]];
                    }
                    dp[i][j]=Math.max(take,nottake);
                }
            }
            return dp[n-1][W];
        }

        public int space(int[] wt, int[] val, int n, int W){
            int[] prev=new int[W+1];
            for(int j=0;j<=W;j++){
                prev[j]=((j/wt[0])*val[0]);
            }
            for(int i=1;i<n;i++){
                int[] cur=new int[W+1];
                for(int j=0;j<=W;j++){
                    int nottake=prev[j];
                    int take=Integer.MIN_VALUE;
                    if(j>=wt[i]){
                        take=val[i]+cur[j-wt[i]];
                    }
                    cur[j]=Math.max(take,nottake);
                }
                prev=cur;
            }
            return prev[W];
        }
}