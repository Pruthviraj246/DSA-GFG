class Solution {
    static int matrixMultiplication(int arr[]) {
        int n=arr.length;
        int[][] dp=new int[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        // return func(1,arr.length-1,arr);
        // return mem(1,arr.length-1,arr,dp);
        return tab(arr);
        
    }
    
    static int func(int i,int j,int[] arr){
        if(i==j) return 0;
        int mini=(int)(1e9);
        for(int k=i;k<j;k++){
            int steps=arr[i-1]*arr[k]*arr[j]+func(i,k,arr)+func(k+1,j,arr);
            if(steps<mini) mini=steps;
        }
        return mini;
    }
    
    static int mem(int i,int j,int[] arr,int[][] dp){
        if(i==j) return 0;
        if(dp[i][j]!=-1) return dp[i][j];
        int mini=(int)(1e9);
        for(int k=i;k<j;k++){
            int steps=arr[i-1]*arr[k]*arr[j]+mem(i,k,arr,dp)+mem(k+1,j,arr,dp);
            if(steps<mini) mini=steps;
        }
        dp[i][j]=mini;
        return dp[i][j];
    }
    
    static int tab(int arr[]){
        int n=arr.length;
        int[][] dp=new int[n][n];
        for(int i=1;i<n;i++) dp[i][i]=0;
        for(int i=n-1;i>=1;i--){
            for(int j=i+1;j<n;j++){
                int mini=(int)(1e9);
                for(int k=i;k<j;k++){
                    int steps=arr[i-1]*arr[k]*arr[j]+dp[i][k]+dp[k+1][j];
                    if(steps<mini) mini=steps;
                }
                dp[i][j]=mini;
            }
        }
        return dp[1][n-1];
    }
}