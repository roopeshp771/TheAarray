import java.util.Scanner;
public class Arraysort {
    public static void main(String[] args) {
     Scanner obj = new Scanner(System.in);
     int n = obj.nextInt();
     int[] arr = new int[n];
     for(int i = 0; i < arr.length; i++){
        arr[i] = obj.nextInt();
     }
        for(int i = 0; i < arr.length;i++){
            for(int j = i+1; j < arr.length; j++){

            
        if(arr[i] > arr[j]){
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }
}
    for(int i = 0; i < arr.length; i++){  
     System.out.print(arr[i] + " ");
    }
    }
}