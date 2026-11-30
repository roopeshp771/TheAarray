import java.util.Scanner;
public class Arraysmallest {
    public static void main(String[] args) {
     Scanner obj = new Scanner(System.in);
     int n = obj.nextInt();
     int[] arr = new int[n];
     for(int i = 0; i < arr.length; i++){
        arr[i] = obj.nextInt();
     }
        int smallest = arr[0];
        for(int i = 1; i < arr.length;i++){
        if(smallest > arr[i]){
            smallest = arr[i];
        }
    }
     
     System.out.println(smallest + " is the smallest");
    }
}
