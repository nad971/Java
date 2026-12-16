import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        
        int i=1;
        while(i<=10){
        System.out.println(i);
        i++;
        }
        
        Scanner scanner=new Scanner(System.in);
        System.out.prinln("введите число ");
        int number=scanner.nextInt();
        
        int i=1;
        while(i<=number){
        System.out.println(i);
        i++;
        }

    }
}