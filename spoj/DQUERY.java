package spoj;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class DQUERY {
    static int[] arr;
    static int n;

   

    public static void main(String[] args) throws IOException{
        BufferedReader br  = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
         n = Integer.parseInt(st.nextToken());
        arr = new int[n];
        st = new StringTokenizer(br.readLine());
        for(int i = 0; i< n;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int currl =0;
        int currr = -1;
        int q = Integer.parseInt(br.readLine());
        while(q-->0){
            st = new StringTokenizer(br.readLine());
            int l = Integer.parseInt(st.nextToken());
            int r = Integer.parseInt(st.nextToken());

           int ans =  getSum(r) - getSum(l-1);
           System.out.println(ans);
        }
        

    }
}
