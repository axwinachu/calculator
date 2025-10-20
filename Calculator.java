import java.util.Scanner;
class Calculator{
    public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Number1");
    int num1=sc.nextInt();
    System.out.println("Enter the Number2");
    int num2=sc.nextInt();
    System.out.println("choose the opration want to perform");
    System.out.println("add=>1,minus=>2,mul=>3,div=>4");
    int operator=sc.nextInt();
    switch (operator) {
        case 1:
            System.out.println(num1+num2);
            break;
        case 2:
            System.out.println(num1-num2);
            break;
        case 3:
            System.out.println(num1*num2);
            break;
        case 4:
            System.out.println(num1/num2);
            break;
        default:
            System.out.println("enter the valid operation");
            break;
    }
    }
}