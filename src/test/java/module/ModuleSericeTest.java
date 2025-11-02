package module;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class ModuleServiceTest {

    @Test
    void saveAndAllModules() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        List<Module> all = svc.allModules();
        assertEquals(1, all.size());
        assertSame(ModuleName.BDA, all.get(0).getReference());
        assertEquals("Big Data", all.get(0).getName());
        assertEquals(30, all.get(0).getNumberHours());
    }

    @Test
    void findByReference_found_caseInsensitive() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);
        svc.saveModule(ModuleName.CRY, "Cryptography", 40);

        Module m = svc.findByReference("bda");
        assertNotNull(m);
        assertSame(ModuleName.BDA, m.getReference());
    }

    @Test
    void findByReference_notFound_returnsNull() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        assertNull(svc.findByReference("GL"));
    }

    @Test
    void findByReference_null_throwsNpe() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        assertThrows(NullPointerException.class, () -> svc.findByReference(null));
    }

    @Test
    void findByReference_blank_throwsIae() {
        ModuleService svc = new ModuleService();
        svc.saveModule(ModuleName.BDA, "Big Data", 30);

        assertThrows(IllegalArgumentException.class, () -> svc.findByReference(""));
        assertThrows(IllegalArgumentException.class, () -> svc.findByReference("   "));
    }

    @Test
    void saveModule_invalidArgs_throw() {
        ModuleService svc = new ModuleService();

        assertThrows(NullPointerException.class, () -> svc.saveModule(null, "X", 10));
        assertThrows(NullPointerException.class, () -> svc.saveModule(ModuleName.BDA, null, 10));
        assertThrows(NullPointerException.class, () -> svc.saveModule(ModuleName.BDA, "X", null));
        assertThrows(IllegalArgumentException.class, () -> svc.saveModule(ModuleName.BDA, "X", -1));
    }

    @Test
    void allModules_initialEmpty() {
        ModuleService svc = new ModuleService();
        assertNull(svc.findByReference("BDA"));
        assertTrue(svc.allModules().isEmpty());
    }
}
