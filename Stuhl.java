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
    public void setDrehbar(boolean drehbar)
    {
        this.drehbar = drehbar;
    }
    public String getFarbe()
    {
        return farbe;
    }
    public int getHoehe()
    {
        return hoehe;
    }
    public boolean getDrehbar()
    {
        return drehbar; 
    }
    public void printstuhl()
    {
        System.out.println(getHoehe() + "cm " + " " + getFarbe()+ " " + getDrehbar() );
    }
    public void setHoehe(int hoehe)
    {
      if (hoehe < 20) {
        System.out.println("Die Stuhlhoehe ist zu niedrig.");
        this.hoehe = 20;
       } else if (hoehe > 120) {
        System.out.println("Die Stuhlhoehe ist zu hoch.");
        this.hoehe = 120;
       } else {
        this.hoehe = hoehe;
       }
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
    public void printStuhl()
    {
      System.out.println("Farbe: " + farbe);
      System.out.println("Hoehe: " + hoehe + " cm");
      System.out.println("Drehbar: " + drehbar);
    }

}