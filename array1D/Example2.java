
public class Example2 {
    public static void main(String[] args) {
        System.out.println("another way of adding elements");
        int[] arr = new int[5];
        double[] drr = new double[3];
        String[] str = new String[2];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        arr[4] = 5;
        System.out.println(arr.length);
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
        System.out.println("---------------");
        drr[0] = 3.863;
        drr[1] = 4.863;
        drr[2] = 5.863;
        System.out.println(drr.length);
        for (int j = 0; j < drr.length; j++) {
            System.out.println(drr[j]);
        }
        System.out.println("---------------");
        str[0] = "apple";
        str[1] = "banana";
        System.out.println(str.length);
        for (int k = 0; k < str.length; k++) {
            System.out.println(str[k]);
        }

    }
}
