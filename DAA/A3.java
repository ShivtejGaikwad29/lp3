package daa;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

class Knapsacknode {
    int val;
    int wt;
    Knapsacknode(int v,int w){
        val = v;
        wt = w;
    }
}


class FractionalKnapsack {
    int knapsack(int[]val , int[] wt , int cp){
        Knapsacknode[] item = new Knapsacknode[val.length];
        
        for(int i=0;i<val.length;i++){
            item[i] = new Knapsacknode(val[i],wt[i]);
        }

        Arrays.sort(item,new Comparator<Knapsacknode>() {
            public int compare(Knapsacknode a , Knapsacknode b){
                double itema = (double) a.val / (double) a.wt;
                double itemb = (double) b.val / (double) b.wt;
                return Double.compare(itemb, itema);
            }
        });

        int profit = 0;
        int rem = cp;
        int i = 0;

        while(i < item.length && rem > 0){
            if(item[i].wt < cp){
                profit += item[i].val;
                rem -= item[i].wt;
                i++;
            }else{
                double fraction = (double) rem / (double) item[i].wt;
                profit += (item[i].val * fraction);
                rem = 0;
                i++;
            }
        }
        return profit;
    }
}

public class A3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of items ");
        int n = sc.nextInt();
        int[] val = new int[n];
        int[] wt = new int[n];

        for(int i=0;i<n;i++){
            System.out.println("Enter the value of item "+(i+1));
            val[i] = sc.nextInt();
        }

        for(int i=0;i<n;i++){
            System.out.println("Enter the Weight of item "+(i+1));
            wt[i] = sc.nextInt();
        }

        System.out.println("Enter the capacity of knapsack ");
        int cp = sc.nextInt(); 

        FractionalKnapsack fkp = new FractionalKnapsack();

        int maxprofit = fkp.knapsack(val, wt, cp);
        System.out.println("maxprofit is "+maxprofit);

        sc.close();
    }
}
