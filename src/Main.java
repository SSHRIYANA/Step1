import java.util.Scanner;
void main() {
    IO.print("Hello World Welcome to Java.");
    Scanner input = new Scanner(System.in);
    IO.println("Enter two numbers:");
    int num1 = input.nextInt();
    int num2 = input.nextInt();
    IO.println("Enter choice\n1. Add\n2. Subtract\n3. Multiplication\n4. Division");
    int choice = input.nextInt();
    switch(choice){
        case 1:
            IO.println(num1+num2);
            break;
        case 2:
            IO.println(num1-num2);
            break;
        case 3:
            IO.println(num1*num2);
            break;
        case 4:
            if(num2==0){
                IO.println("Invalid divisor");
                break;
            }
            else{
                IO.println(num1/num2);
                break;
            }

    }
}