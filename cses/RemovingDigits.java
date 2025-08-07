package cses;

import java.util.*;

 public class RemovingDigits {

    public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int L = n % 10;
    int F = n;
    while(F>= 10){
        F /= 10;
    } 

    int ans = n;
    int count = 0;
    while(ans != 0){
        if(F>L){
            ans -= F;
            count++;
        }else if(F <= L){
            ans -= L;
            count++;
        }
    }

    System.out.println(count);
    sc.close();
    }
    
}
