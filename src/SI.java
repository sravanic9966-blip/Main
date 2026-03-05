import java.util.Scanner;
public class SI
{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter p:");
        int p=sc.nextInt();
        System.out.println("enter r:");
        int r=sc.nextInt();
        System.out.println("enter t:");
        int t=sc.nextInt();
        int SI=(p*r*t)/100;
        System.out.println("total:"+SI);


    }
}
