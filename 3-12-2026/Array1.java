import java.util.Scanner;
public class Array1 {
  public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    System.out.println("Enter the number of cars: ");
    int n = sc.nextInt();
  String[] cars = new String[n];
     cars[0] = "Volvo";
     cars[1] = "BMW";
     cars[2] = "Ford";
     cars[3] = "Mazda";
    for(int i=0;i<cars.length;i++)
      {
      if(cars[i] != null)
        {
        System.out.println(cars[i]);
      }
    }
  }
}