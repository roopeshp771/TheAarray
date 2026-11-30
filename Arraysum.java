
import java.util.Scanner;
public class Arraysum {
    public static void main(String[] args) {
     Scanner obj = new Scanner(System.in);
     int n = obj.nextInt();
     int[] arr = new int[n];
     for(int i = 0; i < arr.length; i++){
        arr[i] = obj.nextInt();
     }   
     int sum = 0;
     for(int i = 0; i < arr.length; i++){
        sum = sum + arr[i];
     }
     System.out.println(sum);
    }
}
