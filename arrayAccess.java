import java.util.Scanner;
class arrayAccess{
    public static void main(String args[]){
        int[] arr={10,20,30,40,50};
        Scanner scan= new Scanner(System.in);
        System.out.print("Enter the index:");
        int i=scan.nextInt();
        if(i>=0 && i<arr.length){
        System.out.println("Element at index "+i+" is: "+arr[i]);
        }else
        System.out.println("Invalid index");
    }

}