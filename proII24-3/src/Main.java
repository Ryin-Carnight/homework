import java.io.PrintStream;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        sleeplion sl1 = new sleeplion("演算機A", 30);
        sleeplion sl2 = new sleeplion("演算機B", 5);
        sleeplion sl3 = new sleeplion("演算機C", 10);
        sleeplion sl4 = new sleeplion("演算機D", 20);
        sleeplion sl5 = new sleeplion("演算機E", 15);
        stdIn.close();

        System.out.println("演算開始!!!");
        sl1.start();
        sl2.start();
        sl3.start();
        sl4.start();
        sl5.start();

    }
}