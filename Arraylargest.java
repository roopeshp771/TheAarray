import java.util.Scanner;
public class Arraylargest {
    public static void main(String[] args) {
     Scanner obj = new Scanner(System.in);
     int n = obj.nextInt();
     int[] arr = new int[n];
     for(int i = 0; i < arr.length; i++){
        arr[i] = obj.nextInt();
     }
        int largest = arr[0];
        for(int i = 1; i < arr.length;i++){
        if(largest < arr[i]){
            largest = arr[i];
        }
    }
     
     System.out.println(largest);
    }
}
