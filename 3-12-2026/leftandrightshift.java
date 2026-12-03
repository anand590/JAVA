import java.util.*;
public class leftandrightshift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=0,b=0,r;
        int n = sc.nextInt();
        int[] arr = new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter the Value of r:");
        int rot = sc.nextInt();
        for(int i=rot;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        for(int j =0;j<rot;j++)
        {
            System.out.print(arr[j]+" ");
        }
        System.out.println("\n");
        for(int i=n-rot;i<n;i++)
        {
            System.out.print(arr[i]+" ");
        }
        for(int j=0;j<n-rot;j++)
        {
            System.out.print(arr[j]+" ");
        }
    }
}
