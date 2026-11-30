import java.util.Scanner;
public class Arraysecond {
    public static void main(String[] args) {
     Scanner obj = new Scanner(System.in);
     int n = obj.nextInt();
     int[] arr = new int[n];
     for(int i = 0; i < arr.length; i++){
        arr[i] = obj.nextInt();
     }
        int largest = arr[0];
        int second = arr[0];
        for(int i = 1; i < arr.length;i++){
        if(largest < arr[i]){
            second = largest;
            largest = arr[i];
        }
        else if(arr[i] > largest && arr[i]!= largest){
            second = arr[i];
        }
    }
     
     System.out.println(second + " is the second lergest");
    }
}
