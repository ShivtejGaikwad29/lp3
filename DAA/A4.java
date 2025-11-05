package daa;

import java.util.Scanner;

class Dpitem {
    int val;
    int wt;
    Dpitem(int v,int w){
        val = v;
        wt = w;
    }
}

public class A4 {

    static int Dpknapsack(Dpitem[] item,int wt){
        int n = item.length;
        int[][] dp = new int[n+1][wt+1];
        
        for(int i=1;i<=n;i++){
            for(int w=1;w<=wt;w++){
                if(item[i-1].wt <= w){
                    dp[i][w] = Math.max(item[i-1].val+dp[i-1][w-item[i-1].wt], dp[i-1][w]);
                }else{
                    dp[i][w] = dp[i-1][w];
                }
            }
        }
        return dp[n][wt];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items ");
        int n = sc.nextInt();

        Dpitem[] item = new Dpitem[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter the value and weight of item "+(i+1));
            int val = sc.nextInt();
            int wt = sc.nextInt();
            item[i] = new Dpitem(val,wt);
        }

        System.out.println("Enter the capacity ");
        int cp = sc.nextInt();

        int maxprofit = Dpknapsack(item,cp);
        System.out.println("maxprofit "+maxprofit);
        sc.close();
    }
}
