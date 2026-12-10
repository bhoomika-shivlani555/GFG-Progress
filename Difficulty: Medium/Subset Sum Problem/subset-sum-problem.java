class Solution {
    public static int isSum(int arr[],int dp[][],int x, int sum)
    {
        if(sum==0)
            return 1;
            
        if(sum<0 || x==arr.length)
            return 0;
        
            
        if(dp[x][sum]!=-1)
            return dp[x][sum];
        
        int take=isSum(arr,dp,x+1,sum-arr[x]);
        int nottake=isSum(arr,dp,x+1,sum);
        
        if(take==1 || nottake==1)
            return dp[x][sum]=1;
        else
            return dp[x][sum]=0;
    }
    static boolean isSubsetSum(int arr[], int sum) {
        Arrays.sort(arr);
        int dp[][]=new int[arr.length][sum+1];
        for(int x=0;x<arr.length;x++)
            Arrays.fill(dp[x],-1);
        
            
        if(isSum(arr,dp,0,sum)==1)
            return true;
        else
            return false;
    }
}