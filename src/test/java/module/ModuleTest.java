package module;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ModuleTest {

    @Test
    void ctorParam_getters_toString() {
        Module m = new Module(ModuleName.BDA, "Big Data Analytics", 42);

        assertEquals(ModuleName.BDA, m.getReference());
        assertEquals("Big Data Analytics", m.getName());
        assertEquals(42, m.getNumberHours());

        String t = m.toString();
        assertTrue(t.contains("reference=BDA"));
        assertTrue(t.contains("name='Big Data Analytics'"));
        assertTrue(t.contains("numberHours=42"));
    }

    @Test
    void noArgCtor_setters_getters_toString() {
        Module m = new Module();

        assertNull(m.getReference());
        assertNull(m.getName());
        assertNull(m.getNumberHours());

        m.setReference(ModuleName.DEV_OPS);
        m.setName("DevOps");
        m.setNumberHours(30);

        assertEquals(ModuleName.DEV_OPS, m.getReference());
        assertEquals("DevOps", m.getName());
        assertEquals(30, m.getNumberHours());

        String t = m.toString();
        assertTrue(t.contains("reference=DEV_OPS"));
        assertTrue(t.contains("name='DevOps'"));
        assertTrue(t.contains("numberHours=30"));
    }

    @Test
    void copyCtor_shallowCopy() {
        Module original = new Module(ModuleName.CRY, "Cryptography", 28);

        Module copy = new Module(original);

        assertNotSame(original, copy);

        assertEquals(original.getReference(), copy.getReference());
        assertEquals(original.getName(), copy.getName());
        assertEquals(original.getNumberHours(), copy.getNumberHours());

        original.setReference(ModuleName.GL);
        original.setName("Graphics & Lighting");
        original.setNumberHours(60);

        assertEquals(ModuleName.GL, original.getReference());
        assertEquals("Graphics & Lighting", original.getName());
        assertEquals(60, original.getNumberHours());

        assertEquals(ModuleName.CRY, copy.getReference());
        assertEquals("Cryptography", copy.getName());
        assertEquals(28, copy.getNumberHours());
    }
}
