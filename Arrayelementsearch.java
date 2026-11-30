import java.util.Scanner;
public class Arrayelementsearch{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n = obj.nextInt();
        int[] arr = new int[n];
        for(int i = 0; i< arr.length;i++){
            arr[i] = obj.nextInt();
    }
        System.out.println("enter your element:");
        int element = obj.nextInt();
        boolean found = false;
        for(int i = 0; i< arr.length; i++){
        if(element == arr[i]){
            System.out.println("Element is found at index of:" + i);
            found = true;
            break;
        }

    }
        if(found == false){
            System.out.println("Element is not found");
        }
    }
    }    

