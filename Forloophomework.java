import java.util.Scanner;
class Main { 
    public static void main(String[] args) {
    Scanner scn = new Scanner(System.in);
    System.out.println("enter a number");
        int n = scn.nextInt();
        int sum = 0 ;
        int x = 0 ;
        int y = 1 ;
        int z = 0 ;
        
        for (int i = 0 ; i <= n ; i++) {
            sum += z = x + y ; 
            x = y ;
            y = z ;
        
           System.out.println(z);
        }
    }
}