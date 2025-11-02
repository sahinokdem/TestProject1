package module;

import org.junit.Test;
import static org.junit.Assert.*;

public class ModuleTest {

    @Test
    public void ctor_getters_toString() {
        Module m = new Module(ModuleName.BDA, "Big Data", 40);

        assertSame(ModuleName.BDA, m.getReference());
        assertEquals("Big Data", m.getName());
        assertEquals(Integer.valueOf(40), m.getNumberHours());

        String s = m.toString();
        assertTrue(s.contains("reference=BDA"));
        assertTrue(s.contains("name='Big Data'"));
        assertTrue(s.contains("numberHours=40"));
    }

    @Test
    public void setters_updateFields() {
        Module m = new Module(ModuleName.CRY, "Crypto", 30);

        m.setName("Cryptography");
        m.setNumberHours(60);

        assertEquals("Cryptography", m.getName());
        assertEquals(Integer.valueOf(60), m.getNumberHours());

        String s = m.toString();
        assertTrue(s.contains("Cryptography"));
        assertTrue(s.contains("60"));
    }

    @Test
    public void copyCtor_shallowCopy() {
        Module original = new Module(ModuleName.GL, "Graphics", 20);
        Module copy = new Module(original);


        assertNotSame(original, copy);
        assertSame(original.getReference(), copy.getReference());
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getNumberHours(), copy.getNumberHours());

  
        original.setName("Rendering");
        original.setNumberHours(99);

        assertEquals("Rendering", original.getName());
        assertEquals(Integer.valueOf(99), original.getNumberHours());

        assertEquals("Graphics", copy.getName());
        assertEquals(Integer.valueOf(20), copy.getNumberHours());
    }
}
