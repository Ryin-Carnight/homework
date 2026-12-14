import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner stdIn = new Scanner(System.in);

        Judge jud = new Judge();
        Dog dog1 = new Dog("Taro", 20.0, 200, jud);
        Dog dog2 = new Dog("Jiro", 10.0, 100, jud);
        Dog dog3 = new Dog("Ichiro", 15.5, 150, jud);
        Dog dog4 = new Dog("Saburo", 15.2, 120, jud);
        stdIn.close();

        System.out.println("レース開始！");
        dog1.start();
        dog2.start();
        dog3.start();
        dog4.start();

    }
}