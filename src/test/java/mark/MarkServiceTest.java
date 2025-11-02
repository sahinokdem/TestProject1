package mark;

import group.Group;
import group.GroupName;
import mark.exception.MarkException;
import module.Module;
import module.ModuleName;
import org.junit.Test;
import student.Student;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.*;
import static util.TestUtil.expectThrows;

public class MarkServiceTest {

    private Student student(String name) {
        return new Student(1, name, LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
    }

    private Module module(ModuleName ref, String name) {
        return new Module(ref, name, 30);
    }

    @Test
    public void createAndAllMarks() {
        MarkService svc = new MarkService();
        svc.createMark(student("Ali"), 5, module(ModuleName.BDA, "BDA"));
        svc.createMark(student("Veli"), 20, module(ModuleName.CRY, "CRY"));

        List<Mark> all = svc.allMarks();
        assertEquals(2, all.size());
        assertEquals(Integer.valueOf(5), all.get(0).getMark());
        assertEquals(ModuleName.BDA, all.get(0).getModule().getReference());
        assertEquals("Ali", all.get(0).getStudent().getFullName());
        assertEquals(Integer.valueOf(20), all.get(1).getMark());
        assertEquals(ModuleName.CRY, all.get(1).getModule().getReference());
        assertEquals("Veli", all.get(1).getStudent().getFullName());
    }

    @Test
    public void createMark_invalidRange_throws() {
        MarkService svc = new MarkService();
        expectThrows(MarkException.class, () -> svc.createMark(student("Ali"), 4, module(ModuleName.BDA, "BDA")));
        expectThrows(MarkException.class, () -> svc.createMark(student("Ali"), 21, module(ModuleName.BDA, "BDA")));
    }

    @Test
    public void createMark_nullArgs_throwNpe() {
        MarkService svc = new MarkService();
        Module bda = module(ModuleName.BDA, "BDA");
        Student ali = student("Ali");

        expectThrows(NullPointerException.class, () -> svc.createMark(null, 10, bda));
        expectThrows(NullPointerException.class, () -> svc.createMark(ali, null, bda));
        expectThrows(NullPointerException.class, () -> svc.createMark(ali, 10, null));
    }

    @Test
    public void findMarkByModule_filtersByModule() {
        MarkService svc = new MarkService();
        Module bda = module(ModuleName.BDA, "BDA");
        Module cry = module(ModuleName.CRY, "CRY");

        svc.createMark(student("Ali"), 10, bda);
        svc.createMark(student("Veli"), 12, bda);
        svc.createMark(student("Ayşe"), 18, cry);

        List<Mark> onlyBda = svc.findMarkByModule(bda);
        assertEquals(2, onlyBda.size());
        assertTrue(onlyBda.stream().allMatch(mm -> mm.getModule().getReference() == ModuleName.BDA));

        List<Mark> onlyCry = svc.findMarkByModule(cry);
        assertEquals(1, onlyCry.size());
        assertEquals("Ayşe", onlyCry.get(0).getStudent().getFullName());
    }

    @Test
    public void findMarkByModule_null_throwsNpe() {
        MarkService svc = new MarkService();
        expectThrows(NullPointerException.class, () -> svc.findMarkByModule(null));
    }

    @Test
    public void bestMarkByModule_returnsTopStudent() {
        MarkService svc = new MarkService();
        Module bda = module(ModuleName.BDA, "BDA");
        Module cry = module(ModuleName.CRY, "CRY");

        svc.createMark(student("Ali"), 10, bda);
        svc.createMark(student("Veli"), 19, bda);
        svc.createMark(student("Ayşe"), 18, cry);

        Student best = svc.bestMarkByModule(bda);
        assertNotNull(best);
        assertEquals("Veli", best.getFullName());
    }

    @Test
    public void bestMarkByModule_noMatch_returnsNull() {
        MarkService svc = new MarkService();
        Module gl = module(ModuleName.GL, "GL");
        assertNull(svc.bestMarkByModule(gl));
    }

    @Test
    public void bestMarkByModule_null_throwsNpe() {
        MarkService svc = new MarkService();
        expectThrows(NullPointerException.class, () -> svc.bestMarkByModule(null));
    }

    @Test
    public void allMarks_initialEmpty_andSearchNoMatch() {
        MarkService svc = new MarkService();
        assertTrue(svc.allMarks().isEmpty());
        assertTrue(svc.findMarkByModule(module(ModuleName.RI, "RI")).isEmpty());
        assertNull(svc.bestMarkByModule(module(ModuleName.RI, "RI")));
    }
}
