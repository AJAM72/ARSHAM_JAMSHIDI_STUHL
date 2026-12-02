public class Stuhllager
{
    private String name;
    private Stuhl stuhl0;
    private Stuhl stuhl1;
    private Stuhl stuhl2;

    public Stuhllager()
    {
        setName("SuperStuhllager");
    }

    public Stuhllager(String name)
    {
        setName(name);
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getName()
    {
        return name;
    }

    public void hinzufugen(Stuhl neu)
    {
        if (stuhl0 == null) {
            stuhl0 = neu;
        } else if (stuhl1 == null) {
            stuhl1 = neu;
        } else if (stuhl2 == null) {
            stuhl2 = neu;
        } else {
            System.out.println("Das Stuhllager ist voll.");
        }
    }

    public void printStuhllager()
    {
        System.out.println(name);

        if (stuhl0 != null) {
            stuhl0.printStuhl();
        }

        if (stuhl1 != null) {
            stuhl1.printStuhl();
        }

        if (stuhl2 != null) {
            stuhl2.printStuhl();
        }
    }

    public int anzStuhl()
    {
        int anz = 0;

        if (stuhl0 != null) {
            anz++;
        }

        if (stuhl1 != null) {
            anz++;
        }

        if (stuhl2 != null) {
            anz++;
        }

        return anz;
    }

    public int anzDrehbar()
    {
        int anz = 0;

        if (stuhl0 != null && stuhl0.getDrehbar()) {
            anz++;
        }

        if (stuhl1 != null && stuhl1.getDrehbar()) {
            anz++;
        }

        if (stuhl2 != null && stuhl2.getDrehbar()) {
            anz++;
        }

        return anz;
    }

    public int minHoehe()
    {
        int min = 999999;

        if (stuhl0 != null && stuhl0.getHoehe() < min) {
            min = stuhl0.getHoehe();
        }

        if (stuhl1 != null && stuhl1.getHoehe() < min) {
            min = stuhl1.getHoehe();
        }

        if (stuhl2 != null && stuhl2.getHoehe() < min) {
            min = stuhl2.getHoehe();
        }

        return min;
    }

    public int maxHoehe()
    {
        int max = -9999;

        if (stuhl0 != null && stuhl0.getHoehe() > max) {
            max = stuhl0.getHoehe();
        }

        if (stuhl1 != null && stuhl1.getHoehe() > max) {
            max = stuhl1.getHoehe();
        }

        if (stuhl2 != null && stuhl2.getHoehe() > max) {
            max = stuhl2.getHoehe();
        }

        return max;
    }

    public int maxHoeheOhneDrehbar()
    {
        int max = -9999;

        if (stuhl0 != null && !stuhl0.getDrehbar() && stuhl0.getHoehe() > max) {
            max = stuhl0.getHoehe();
        }

        if (stuhl1 != null && !stuhl1.getDrehbar() && stuhl1.getHoehe() > max) {
            max = stuhl1.getHoehe();
        }

        if (stuhl2 != null && !stuhl2.getDrehbar() && stuhl2.getHoehe() > max) {
            max = stuhl2.getHoehe();
        }

        return max;
    }
}