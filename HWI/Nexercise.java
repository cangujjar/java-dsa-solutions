package HWI;

import java.util.*;
class Nexercise {

    public static void main(String[] args ){
        Scanner sc = new Scanner(System.in);
        int E = sc.nextInt();
        int N = sc.nextInt();

        int []arr = new int[N];
        for(int i = 0; i< N; i++){
            arr[i] = sc.nextInt();
        }

        Arrays.sort(arr);
        int i = 0, j = N-1;
        while(i<j){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        int max = 2;
        int count = 1;
        // while(E != 0){
            for(int k = 0; k<N; k++){
                E -= arr[k];
                max -= 1;
               
                if(E != 0 && max != 0){
                     E -= arr[k];
                     count++;
                }
                 count ++;
        }
      //  }
      if(E != 0 ){
        System.out.println(-1);
      }
        System.out.println(count);
        sc.close();
        
    }

    
    
}