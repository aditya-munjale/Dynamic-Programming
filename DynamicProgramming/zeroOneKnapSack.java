package DynamicProgramming;
import java.util.*;

import java.util.Arrays;

public class zeroOneKnapSack {

    static int[][] t;

    public static int knapsack(int val[], int wt[], int W, int n){

        //base condition
        if(W==0 || n==0){
            return 0;
        }

        if(t[n][W] != -1){
            return t[n][W];
        }

        //chice daigram
        if(wt[n-1] <= W){
           return t[n][W] =  Math.max(val[n-1] + knapsack(val,wt,W-wt[n-1],n-1) , knapsack(val,wt,W,n-1));
        }

        else {
            return t[n][W] = knapsack(val, wt, W, n-1);
        }
        
    }
    public static void main(String[] args) {
        int val[] = {1,2,3};
        int wt[] = {4,5,1};
        int W = 4;

        int n = val.length;

        t = new int[n+1][W+1];

        for (int i = 0; i <= n; i++) {
           Arrays.fill(t[i], -1);
        }


       System.out.println( knapsack(val,wt,W,n));
    }
}
