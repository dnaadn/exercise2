import java.util.Random;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner s= new Scanner(System.in);

        /*1.Write a program that checks the role of the user*/

        System.out.println("Please enter your role (admin/superuser/user)");
        String role = s.nextLine();

        if(role.equals("admin")) {
            System.out.println("Welcome admin");
        }
           else if(role.equals("superuser")){
                System.out.println("Welcome superuser");
            }
            else if (role.equals("user")) {
                System.out.println("welcome user");

            }

            /*2.Take three numbers from the user and print the greatest number.*/

        System.out.println("please input number 1");
        int number1= s.nextInt();
        System.out.println("Please input number 2");
        int number2= s.nextInt();
        System.out.println("Please input number 3 ");
        int number3= s.nextInt();
        s.nextLine();

        if(number1>number2 && number1>number3){
            System.out.println("The greatest number is " +number1);
        } else if (number2>number1 && number2>number3) {
            System.out.println("The greatest number is " +number2);

        }else System.out.println("The greatest number is : " +number3);

        /*3.Write a Java program that generates an integer between 1 and 7
and displays the name of the weekday.*/

        Random r = new Random();
        int random = r.nextInt(7)+1;

        if(random==1) System.out.println("sunday");
        else if(random==2) System.out.println("Monday");
        else if(random==3) System.out.println("Tuesday");
        else if(random==4) System.out.println("wednesday");
        else if(random==5) System.out.println("Thursday");
        else if (random==6) System.out.println("Friday");
        else System.out.println("Saturday");


        /*4. Write a program that takes a numeric score as input and prints
the corresponding letter grade*/

        System.out.println("Enter your numeric score");
        int score= s.nextInt();
        System.out.println("Numeric score :"+score);

        if(score>=90 && score<100){
            System.out.println("Letter grade: A");

        } else if (score>=80 && score<90) {
            System.out.println("Letter grade : B");

        } else if (score>=70 && score<80) {
            System.out.println("Letter grade : C");

        } else if (score>=60 && score<70) {
            System.out.println("Letter grade : D");

        } else if (score>=0 && score<60) {
            System.out.println("Letter grade : F");

        }

        /*5. Write a Java program that takes a person's age as input and
categorizes them into one of three age categories: "Child,"
//"Teenager," or "Adult" using an if statement.*/

        System.out.println("Enter your age : ");
        int age = s.nextInt();

        if(age<13){
            System.out.println("you are a child");
        } else if (age>=13 && age<=19) {
            System.out.println("you are a teenager");

        } else if (age>=20) {
            System.out.println("you are an adult");

        }
    }

    }
