import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        System.out.print("hello");

        int a=9;
        string b="stroka";
        double c=3.9;
        int s=12+13;
        double del=a/c;

        Scanner scanner=new Scanner(System.in);
        System.out.prinln("Введите свое имя: ");
        String name=scanner.nextLine();
        System.out.prinln("Введите свой возраст: ");
        int age=scanner.nextInt();

        System.out.prinln("Привет"+name);
    }
}