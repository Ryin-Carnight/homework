import java.util.Random;

public class Dog extends Thread
{
    private String name;
    private double stride, distance;
    private int step, point, positive, good;
    private Judge jud;

    Random random = new Random();

    public Dog(String name, double stride, int step, Judge jud)
    {
        this.name = name;
        this.stride = stride;
        this.step = step;
        this.point = 200;
        this.good = 0;
        this.positive = 0;
        this.distance = 0.0;
        this.jud = jud;
    }

    public void run()
    {
        for(;this.distance < 600;)
        {

            try{
                Thread.sleep(this.step);
                this.good = random.nextInt(100) + 1;
                if(this.good == 1)
                {
                    this.positive = 10;
                    System.out.println(this.name + "が絶好調！！");
                }
                if(this.positive > 0)
                {
                    this.distance += this.stride;
                    this.positive--;
                    if(this.positive == 0)System.out.println(this.name + "は絶好調じゃなくなった");
                }
                this.distance += this.stride;
                if(this.distance >= this.point)
                {
                    System.out.println(this.name + "が" + this.point + "に到達！");
                    this.point *= 2;

                }
            }catch(InterruptedException e)
            {
                System.out.println(e);
            }
        }
        synchronized (jud) {
            jud.setgoal();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            String message = jud.getgoal(this.name);
            System.out.println(message);
        }
    }
}
