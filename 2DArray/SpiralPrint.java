import java.util.Scanner;

public class SpiralPrint {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int [][] arr = new int[n][m];
        for(int i = 0; i< arr.length; i++){
            for(int j = 0; j< arr[0].length; j++){
                 arr[i][j] = sc.nextInt();
            }
        }
        int minr = 0;
        int minc = 0;
        int maxr = arr.length -1;
        int maxc = arr[0].length -1;
        int totalNo = n * m;
        int count  = 0;
        while(count < totalNo){
            for(int i = minr , j = minc ; i<=maxr && count<totalNo; i++){
                System.out.print(arr[i][j] + " ");
                count++;
            }
            minc++;

             for(int i = maxr, j = minc ; j<=maxc && count<totalNo; j++){
                System.out.print(arr[i][j] + " ");
                count++;
            }
            maxr--;

             for(int i = maxr , j = maxc ; i>= minr && count<totalNo; i--){
                System.out.print(arr[i][j] + " ");
                count++;
            }
            maxc--;

            for(int i = minr , j = maxc; j>= minc && count<totalNo; j--){
                System.out.print(arr[i][j] + " ");
                count++;
            }
            minr++;
 
        }
        sc.close();
    }
}
