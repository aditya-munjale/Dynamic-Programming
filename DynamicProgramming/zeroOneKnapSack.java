package DynamicProgramming;

public class zeroOneKnapSack {

    public static int knapsack(int val[], int wt[], int W, int n){
        //base condition
        if(W==0 || n==0){
            return 0;
        }


        //chice daigram
        if(wt[n-1] <= W){
           return Math.max(val[n-1] + knapsack(val,wt,W-wt[n-1],n-1) , knapsack(val,wt,W,n-1));
        }

        else {
            return knapsack(val, wt, W, n-1);
        }
        
    }
    public static void main(String[] args) {
        int val[] = {1,2,3};
        int wt[] = {4,5,1};
        int W = 4;

        int n = val.length;

       System.out.println( knapsack(val,wt,W,n));
    }
}
