import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        atm obj = new atm();
        obj.selectprocess(sc);
        sc.close();
    }
}
