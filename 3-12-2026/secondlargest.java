
import java.util.*;
public class secondlargest {
    public static void main(String[] args) 
    {
    Scanner sc= new Scanner(System.in);    
    int n = sc.nextInt();
    int[] arr=new int[n];
    for(int i=0;i<n;i++)
    {
        arr[i]=sc.nextInt();
    }
    int a=0,b=0;
    for(int i=0;i<n;i++)
    {
        if(arr[i]>a)
        {
            b=a;
            a=arr[i];
        }
        else if(arr[i]<a && arr[i]>b)
        {
            b=arr[i];
        }
    }
    System.out.println("Second Largest="+b);

    }

}
