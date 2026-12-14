public class Judge
{
    private String[] rank = new String[4];
    private int i = -1;

    Judge()
    {
        rank[0] = "が1位でゴール！！";
        rank[1] = "が2位でゴール！！";
        rank[2] = "が3位でゴール！！";
        rank[3] = "が4位でゴール！！";
    }

    public String getgoal(String name)
    {
        return name + rank[i];
    }

    public void setgoal()
    {
        i++;
    }
}
