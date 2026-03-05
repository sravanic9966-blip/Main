import java.util.Scanner;
public class Student {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        String S = sc.nextLine();
        int x = sc.nextInt();
        int y = sc.nextInt();
        String B = sc.next();
        System.out.println("------student form--------");
        System.out.println("student name:"+S);
        System.out.println("roll number:" + x);
        System.out.println("age:" + y);
        System.out.println("branch:" + B);
    }
}