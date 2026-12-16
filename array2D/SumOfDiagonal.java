import java.util.*;
public class SumOfDiagonal {
    public static void main(String[] args) {
        int[][] a = { { 4, 10, 9 }, { 12, 2, 7 }, { 5, 3, 16 } };
        int sum = 0;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (i == j || i + j == a.length - 1) {
                    sum += a[i][j];
                }
            }
        }
        for (int i = 0; i < a.length; i++) {
            System.out.println(Arrays.toString(a[i]));
        }
        System.out.println("Sum of diagonals is: " + sum);
        diagonal(a);
    }

    public static void diagonal(int[][] a){
        int sum=0;
        for(int i=0;i<a.length;i++){
            sum += a[i][i];
            if(i!=a.length-1-i){
                sum+=a[i][a.length-1-i];
            }
        }
        System.out.println("sumof diagonal using single for loop : "+sum);
    }
}
