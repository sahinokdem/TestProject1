package module;

import org.junit.Test;
import java.util.List;

import static org.junit.Assert.*;
import static util.TestUtil.expectThrows;

public class ModuleServiceTest {

    @Test
    public void saveAndAllModules() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        List<Module> all = svc.allModules();
        assertEquals(1, all.size());
        assertSame(ModuleName.BDA, all.get(0).getReference());
        assertEquals("Big Data", all.get(0).getName());
        assertEquals(Integer.valueOf(30), all.get(0).getNumberHours());
    }

    @Test
    public void findByReference_found_caseInsensitive() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);
        svc.saveModule(ModuleName.CRY, "Cryptography", 40);

        Module m = svc.findByReference("bda");
        assertNotNull(m);
        assertSame(ModuleName.BDA, m.getReference());
    }

    @Test
    public void findByReference_notFound_returnsNull() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        assertNull(svc.findByReference("GL"));
    }

    @Test
    public void findByReference_null_throwsNpe() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        expectThrows(NullPointerException.class, () -> svc.findByReference(null));
    }

    @Test
    public void findByReference_blank_throwsIae() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        expectThrows(IllegalArgumentException.class, () -> svc.findByReference(""));
        expectThrows(IllegalArgumentException.class, () -> svc.findByReference("   "));
    }

    @Test
    public void saveModule_invalidArgs_throw() {
        ModuleService svc = new ModuleService();

        expectThrows(NullPointerException.class, () -> svc.saveModule(null, "X", 10));
        expectThrows(NullPointerException.class, () -> svc.saveModule(ModuleName.BDA, null, 10));
        expectThrows(NullPointerException.class, () -> svc.saveModule(ModuleName.BDA, "X", null));
        expectThrows(IllegalArgumentException.class, () -> svc.saveModule(ModuleName.BDA, "X", -1));
    }

    @Test
    public void allModules_initialEmpty() {
        ModuleService svc = new ModuleService();
        assertNull(svc.findByReference("BDA"));
        assertTrue(svc.allModules().isEmpty());
    }
}
