package daa;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Scanner;

class Hfnode{
    char c;
    int freq;
    Hfnode left,right;
    Hfnode(char c,int freq){
        this.c = c;
        this.freq = freq;
        left = null;
        right = null;
    }
}

class Huffman{
    ArrayList<String> Hffmancodefun(String str , int[] freq) {
        int n = str.length();

        PriorityQueue<Hfnode> pq = new PriorityQueue<>((a,b)->{
            if(a.freq < b.freq) return -1;
            if(a.freq == b.freq) return 0;
            return 1;
        });

        for(int i=0;i<n;i++){
            Hfnode newnHnode = new Hfnode(str.charAt(i), freq[i]);
            pq.add(newnHnode);
        }

        while(pq.size() >= 2){
            Hfnode l = pq.poll();
            Hfnode r = pq.poll();

            Hfnode tmp = new Hfnode(' ', l.freq+r.freq);
            tmp.left = l;
            tmp.right = r;
            pq.add(tmp);
        }

        ArrayList<String> ans = new ArrayList<>();
        Hfnode root = pq.poll();
        Preorderhc(root,ans,"");
        return ans;
    }

    private void Preorderhc(Hfnode root, ArrayList<String> ans, String curr) {
        if(root == null) return;

        if(root.left == null && root.right == null){
            ans.add(root.c+" : " +curr); 
        }

        Preorderhc(root.left, ans,curr+'0');
        Preorderhc(root.right, ans,curr+'1');
    }
}


public class A2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string of characters");
        String str = sc.nextLine();
        System.out.println("Enter the frequency of characters");
        int n = str.length();
        int[] freq = new int[n];
        for(int i=0;i<n;i++){
            System.out.println("Enter freq for "+str.charAt(i));
            freq[i] = sc.nextInt();
        }
        Huffman hf = new Huffman();
        ArrayList<String> ans = hf.Hffmancodefun(str, freq);
        for(int i=0;i<ans.size();i++){
            System.out.println(ans.get(i));
        }
        sc.close();
    }   
}
