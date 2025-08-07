package cses;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DynamicRangeMinimumQueries {
    static int[] arr;
    static long[] seg;

    public static void buildST(int idx, int low, int high){
        if(low == high){
            seg[idx] = arr[low];
            return;
        }
        int mid = low + (high - low) / 2;

        buildST(2 * idx + 1, low, mid);
        buildST(2 * idx + 2, mid+1, high);

        seg[idx] = Math.min(seg[2*idx+1] , seg[2*idx+2]);
    }

    public static long range(int idx,int low,int high, int l,int r){
        if(low>= l && high<= r){
            return seg[idx];
        }
        if(low > r || high<l){
            return Long.MAX_VALUE;
        }
        int mid = low + (high - low) / 2;

        long left = range(2*idx+1, low, mid, l, r);
        long right = range(2*idx+2, mid+1, high, l, r);

        return Math.min(left,right);
    }

    public static void update(int idx, int low, int high,int i, int nv){
        if(low == high){
            seg[idx] = nv;
            return;
        }
        int mid = low + (high - low) / 2;
        if(i<= mid){
            update(2*idx+1, low, mid,i, nv);
        }else{
            update(2*idx+2, mid+1, high,i, nv);
        }

        seg[idx] = Math.min(seg[2*idx+1], seg[2*idx+2]);
    }
    public static void main(String []args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        arr = new int[n];
        for(int i = 0; i<n;i++){
            arr[i] = Integer.parseInt(st.nextToken());
        }

        seg = new long[4*n];
        buildST(0, 0, n-1);

        StringBuilder out = new StringBuilder(q * 10); 
        while(q-- > 0){
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            int idx = 0;
            int low = 0;
            int high = n-1;
            int l = b-1;
            int r = c-1;
            int i = b-1;
            int nv = c;
            if(a==1){
                update(idx,low,high,i,nv);
            }

            if(a==2){
                out.append(range(idx,low,high,l,r)).append("\n");
            }
        }
        System.out.print(out);
        
    }
}
