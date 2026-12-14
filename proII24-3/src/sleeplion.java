import java.util.Random;

public class sleeplion extends Thread
{
    private String name;
    private int num, sleeptime;
    Random random = new Random();

    public sleeplion(String name, int num)
    {
        this.name = name;
        this.num = num;
        this.sleeptime = random.nextInt(500) + 500;

    }

    public void run()
    {
        System.out.println(this.name + "は演算中...");
        try {
            Thread.sleep(this.sleeptime);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        synchronized (System.out)
        {
            System.out.print(this.name + "[");
            for(int i = 0; i < this.num - 1; i++)
            {
                try {
                    Thread.sleep(10);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                System.out.print(i + ",");
                System.out.flush();
            }
            System.out.println(this.num -1 + "]");
        }
    }
}
