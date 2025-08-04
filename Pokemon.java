public class Pokemon {
    public String name;
    public int health;
    private String type;
    public static int counter;
    //amro mohammed
	//bara aboseif

    public Pokemon()
    {
       counter++;
    }
    public Pokemon(String a,int b,String c)
    {
        name=a;
        setHealth(b);
        setType(c);
        counter++;
    }
    public void attack()
    {
        System.out.println (name+" is attack");
    }
    public void avolve()
    {
        System.out.print(name+" is evolve");
    }
    public void caught()
    {
        System.out.print(name+" is caught");
    }
    public String info()
    {
        return "Name : "+name+" \nhealth"+getHealth() +"\ntype : "+getType()+"\nnumbers of Pokemon : "+counter;
    }
    public void setHealth(int a)
    {
        health=a;
    }
    public int getHealth()
    {
        return health;
    }
    public void setType(String a)
    {
        type=a;
    }
    public String getType()
    {
        return type;
    }

}
