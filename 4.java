import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.prinln("Ввудите номер дня недели");
        int day=scanner.nextInt();
        switch (day){
            case 1:
                System.out.prinln("понедельник");
                break;
            case 2:
                System.out.prinln("вторник");
                break;
            case 3:
                System.out.prinln("среда");
                break;
            case 4:
                System.out.prinln("четверг");
                break;
            case 5:
                System.out.prinln("пятница");
                break;
            case 6:
                System.out.prinln("суббота");
                break;
            case 7:
                System.out.prinln("воскресенье");
                break;
            default:
                System.out.prinln("Ошибка. Неизвестный день");
        }
    }
}