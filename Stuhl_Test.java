import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class Stuhl_Test
{
    @Test
    public void testKonstruktor()
    {
        Stuhl stuhl = new Stuhl("Rot", 70, true);

        assertEquals("Rot", stuhl.getFarbe());
        assertEquals(70, stuhl.getHoehe());
        assertTrue(stuhl.getDrehbar());
    }

    @Test
    public void testKonstruktorFarbe()
    {
        Stuhl stuhl = new Stuhl("Gruen");

        assertEquals("Gruen", stuhl.getFarbe());
        assertEquals(45, stuhl.getHoehe());
        assertTrue(stuhl.getDrehbar());
    }

    @Test
    public void testKonstruktorHoehe()
    {
        Stuhl stuhl = new Stuhl(80);

        assertEquals("rot", stuhl.getFarbe());
        assertEquals(80, stuhl.getHoehe());
        assertFalse(stuhl.getDrehbar());
    }

    @Test
    public void testKonstruktorDrehbar()
    {
        Stuhl stuhl = new Stuhl(false);

        assertEquals("blau", stuhl.getFarbe());
        assertEquals(46, stuhl.getHoehe());
        assertFalse(stuhl.getDrehbar());
    }

    @Test
    public void testSetFarbe()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        stuhl.setFarbe("Blau");

        assertEquals("Blau", stuhl.getFarbe());
    }

    @Test
    public void testSetDrehbar()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        stuhl.setDrehbar(true);
        assertTrue(stuhl.getDrehbar());

        stuhl.setDrehbar(false);
        assertFalse(stuhl.getDrehbar());
    }

    @Test
    public void testHoeheGueltig()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        stuhl.setHoehe(20);
        assertEquals(20, stuhl.getHoehe());

        stuhl.setHoehe(70);
        assertEquals(70, stuhl.getHoehe());

        stuhl.setHoehe(120);
        assertEquals(120, stuhl.getHoehe());
    }

    @Test
    public void testHoeheZuNiedrig()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        stuhl.setHoehe(19);

        assertEquals(20, stuhl.getHoehe());
    }

    @Test
    public void testHoeheZuHoch()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        stuhl.setHoehe(121);

        assertEquals(120, stuhl.getHoehe());
    }

    @Test
    public void testBerechneZweiWerte()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        assertEquals(8, stuhl.berechne(2, 3));
    }

    @Test
    public void testBerechneDreiWerte()
    {
        Stuhl stuhl = new Stuhl("Rot", 40, false);

        assertEquals(26, stuhl.berechne(1, 2, 3));
    }
}