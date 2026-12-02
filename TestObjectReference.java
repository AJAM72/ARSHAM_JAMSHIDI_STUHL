public class TestObjectReference
{
    public void testen()
    {
        Stuhl a, b, c, d, e;

        b = new Stuhl("Rot", 85, false);
        a = new Stuhl("Blau", 90, false);
        d = b;
        d.setHoehe(92);
        e = new Stuhl("Grau", 100, true);
        c = a;

        b = e;
        b.setHoehe(105);
        a.setDrehbar(true);
        c.setFarbe("Gruen");

        e = d;
        e.setFarbe("Schwarz");
        e.setDrehbar(true);
        d = new Stuhl("Weiss", 78, false);
        d.setHoehe(80);

        a = b;
        a.setFarbe("Gelb");
        c.setHoehe(88);
        b.setDrehbar(false);

        e = c;
        e.setHoehe(95);
        c = new Stuhl("Braun", 110, true);
        c.setFarbe("Violett");

        System.out.println(a);
        a.printStuhl();
        System.out.println(b);
        b.printStuhl();
        System.out.println(c);
        c.printStuhl();
        System.out.println(d);
        d.printStuhl();
        System.out.println(e);
        e.printStuhl();
    }
}