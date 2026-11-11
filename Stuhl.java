public class Stuhl
{
    private String  farbe;
    private int     hoehe;
    private boolean drehbar;
    
    public Stuhl(String neuFarbe, int neuHoehe, boolean neuDrehbar)
    {
        setFarbe(neuFarbe);
        setHoehe(neuHoehe);
        setDrehbar(neuDrehbar);
    }
    public Stuhl(String farbe)
    {
        setFarbe(farbe);
        setHoehe(45);
        setDrehbar(true);    
    }
    public Stuhl(int hoehe)
    {
        setFarbe("rot");
        setHoehe(hoehe);
        setDrehbar(false);
    }
    public Stuhl(boolean drehbar)
    {
        setFarbe("blau");
        setHoehe(46);
        setDrehbar(drehbar);
    }
    public void setFarbe(String farbe)
    {
      this.farbe = farbe;  
    }
    public void setHoehe(int hoehe)
    {
        this.hoehe = hoehe;
    }
    public void setDrehbar(boolean drehbar)
    {
        this.drehbar = drehbar;
    }
    public String getFarbe()
    {
        return farbe;
    }
    public String getHoehe()
    {
        return hoehe + " cm";
    }
    public boolean getDrehbar()
    {
        return drehbar; 
    }
    public void printstuhl()
    {
       // System.out.println("schwarz"+ " " + "Stuhl:" + "45cm"+ "-" + "true");
        System.out.println(getHoehe() + " " + getFarbe()+ " " + getDrehbar() );
    }
    public void setHoehe()
    {
        if ((hoehe >=30 )&& (hoehe <=50))
        this.hoehe = hoehe;
    }
    public int berechne(int x, int y)
    {
        int z;
        z = (x + y)*2 - x;
        return z;
    }
    public int berechne(int a, int b, int c)
    {
        int e;
        e = berechne(b, 5) + berechne(a, c) + berechne(c, b);
        return e;
    }

}