

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class StuhllagerTest
{
    @Test
    public void testAnzStuhl()
    {
        Stuhllager lager = new Stuhllager();
        Stuhl rot = new Stuhl("Rot", 40, false);
        Stuhl blau = new Stuhl("Blau", 45, true);
        Stuhl gruen = new Stuhl("Gruen", 50, false);
        Stuhl gelb = new Stuhl("Gelb", 35, true);

        assertEquals(0, lager.anzStuhl());

        lager.hinzufugen(rot);
        assertEquals(1, lager.anzStuhl());

        lager.hinzufugen(blau);
        assertEquals(2, lager.anzStuhl());

        lager.hinzufugen(gruen);
        assertEquals(3, lager.anzStuhl());

        lager.hinzufugen(gelb);
        assertEquals(3, lager.anzStuhl());
    }

    @Test
    public void testAnzDrehbar0()
    {
        Stuhllager lager = new Stuhllager();
        assertEquals(0, lager.anzDrehbar());

        lager.hinzufugen(new Stuhl("Rot", 40, false));
        lager.hinzufugen(new Stuhl("Blau", 45, false));
        lager.hinzufugen(new Stuhl("Gruen", 50, false));

        assertEquals(0, lager.anzDrehbar());
    }

    @Test
    public void testAnzDrehbar1()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 40, false));
        lager.hinzufugen(new Stuhl("Blau", 45, true));
        lager.hinzufugen(new Stuhl("Gruen", 50, false));

        assertEquals(1, lager.anzDrehbar());
    }

    @Test
    public void testAnzDrehbar2()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 40, true));
        lager.hinzufugen(new Stuhl("Blau", 45, false));
        lager.hinzufugen(new Stuhl("Gruen", 50, true));

        assertEquals(2, lager.anzDrehbar());
    }

    @Test
    public void testAnzDrehbar3()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 40, true));
        lager.hinzufugen(new Stuhl("Blau", 45, true));
        lager.hinzufugen(new Stuhl("Gruen", 50, true));

        assertEquals(3, lager.anzDrehbar());
    }

    @Test
    public void testHoeheLeer()
    {
        Stuhllager lager = new Stuhllager();

        assertEquals(999999, lager.minHoehe());
        assertEquals(-9999, lager.maxHoehe());
    }

    @Test
    public void testMinHoehe0()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 20, false));
        lager.hinzufugen(new Stuhl("Blau", 70, true));
        lager.hinzufugen(new Stuhl("Gruen", 120, false));

        assertEquals(20, lager.minHoehe());
    }

    @Test
    public void testMinHoehe1()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 70, false));
        lager.hinzufugen(new Stuhl("Blau", 20, true));
        lager.hinzufugen(new Stuhl("Gruen", 120, false));

        assertEquals(20, lager.minHoehe());
    }

    @Test
    public void testMinHoehe2()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 70, false));
        lager.hinzufugen(new Stuhl("Blau", 120, true));
        lager.hinzufugen(new Stuhl("Gruen", 20, false));

        assertEquals(20, lager.minHoehe());
    }

    @Test
    public void testMaxHoehe0()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 120, false));
        lager.hinzufugen(new Stuhl("Blau", 70, true));
        lager.hinzufugen(new Stuhl("Gruen", 20, false));

        assertEquals(120, lager.maxHoehe());
    }

    @Test
    public void testMaxHoehe1()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 70, false));
        lager.hinzufugen(new Stuhl("Blau", 120, true));
        lager.hinzufugen(new Stuhl("Gruen", 20, false));

        assertEquals(120, lager.maxHoehe());
    }

    @Test
    public void testMaxHoehe2()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 20, false));
        lager.hinzufugen(new Stuhl("Blau", 70, true));
        lager.hinzufugen(new Stuhl("Gruen", 120, false));

        assertEquals(120, lager.maxHoehe());
    }

    @Test
    public void testMaxFestLeer()
    {
        Stuhllager lager = new Stuhllager();

        assertEquals(-9999, lager.maxHoeheOhneDrehbar());
    }

    @Test
    public void testMaxFestNurDrehbar()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 40, true));
        lager.hinzufugen(new Stuhl("Blau", 60, true));
        lager.hinzufugen(new Stuhl("Gruen", 80, true));

        assertEquals(-9999, lager.maxHoeheOhneDrehbar());
    }

    @Test
    public void testMaxFestGemischt()
    {
        Stuhllager lager = new Stuhllager();

        lager.hinzufugen(new Stuhl("Rot", 40, false));
        lager.hinzufugen(new Stuhl("Blau", 100, true));
        lager.hinzufugen(new Stuhl("Gruen", 70, false));

        assertEquals(70, lager.maxHoeheOhneDrehbar());
    }
}

