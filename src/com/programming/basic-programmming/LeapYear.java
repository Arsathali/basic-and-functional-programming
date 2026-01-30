import java.util.Scanner;

public class LeapYear {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter the Year: ");
        int year = sc.nextInt();

        int temp = year;
        int c=0;
        while(temp>0){
            temp/=10;
            c++;
        }

        if(c!=4){
            System.out.println("Enter valid year of 4 digits....");
        }

        if(year%400 ==0){
            System.out.println("Leap Year");
        }else if(year%4==0 && year%100!=0){
            System.out.println("Leap Year");
        }else{
            System.out.println("Not a leap Year");
        }
    }
}
