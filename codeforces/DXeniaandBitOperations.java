package codeforces;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DXeniaandBitOperations {
    static int []arr;
    static int []seg;

    public static void buildST(int idx, int low, int high, int l){
        if(low == high){
            seg[idx] = arr[low];
            return;
        }

        int mid = low + (high-low)/2;

        buildST(2*idx+1, low, mid, l-1);
        buildST(2*idx+2, mid+1, high, l-1);

        if(l%2 == 1){
            seg[idx] = seg[2*idx+1] | seg[2*idx+2];
        }else{
            seg[idx] = seg[2*idx+1] ^ seg[2*idx+2];
        }
        
    }

    public static void update(int idx, int low,int high,int i,int nv,int l){
        if(low == high){
            seg[idx] = nv;
            return;
        }

        int mid = low + (high-low)/2;

        if(i<=mid){
            update(2*idx+1, low, mid, i, nv, l-1);
        }else{
            update(2*idx+2, mid+1, high, i, nv, l-1);
        }

        if(l%2 == 1){//odd level
            seg[idx] = seg[2*idx+1] | seg[2*idx+2];//OR
        }else{
            seg[idx] = seg[2*idx+1] ^ seg[2*idx+2];//XOR
        }
            
    }

    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int p = Integer.parseInt(st.nextToken());//as given in form of exponential
        int q = Integer.parseInt(st.nextToken());

        int n = 1<<p;// so it assigns it as this in 2 power 'p' based on question

        arr = new int[n];

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i<n;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int l = (int)(Math.log(n) / Math.log(2));
        seg = new int[4*n];
        buildST(0,0,n-1,l);

        
        StringBuilder out = new StringBuilder(n*10);
        while(q-- >0){
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken()) -1;
            int nv = Integer.parseInt(st.nextToken());

            int idx = 0;
            int low = 0;
            int high = n-1;
            
            update(idx,low,high,i,nv,l);
            out.append(seg[0]).append("\n");
        }
        System.out.print(out);

    }
}
