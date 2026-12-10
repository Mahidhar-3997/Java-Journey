import java.util.Arrays;

public class PrintEveandOdd {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
        int[] even = new int[a.length / 2];
        int[] odd = new int[a.length - even.length];
        int e = 0;
        int o = 0;
        for(int i=0;i<a.length;i++){
            if(i%2==0){
                even[e] = a[i];
                e++;
            }
            else{
                odd[o] = a[i];
                o++;
            }
        }
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(even));
        System.out.println(Arrays.toString(odd));
        
    }
}
