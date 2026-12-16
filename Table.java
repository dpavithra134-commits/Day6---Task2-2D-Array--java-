import java.util.Scanner;
public class Table{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the table no:");
        int a = sc.nextInt();
        for(int i=1;i<=20;i++){
            System.out.println(i+"x"+a+"="+i*a);

        }
       
    }
}