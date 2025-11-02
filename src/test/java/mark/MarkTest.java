package mark;

import group.Group;
import group.GroupName;
import module.Module;
import module.ModuleName;
import org.junit.Test;
import student.Student;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class MarkTest {

    @Test
    public void ctor_getters_toString() {
        Student st = new Student(1, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        Module m = new Module(ModuleName.BDA, "Big Data", 40);

        Mark mark = new Mark(st, 95, m);

        assertSame(st, mark.getStudent());
        assertEquals(Integer.valueOf(95), mark.getMark());
        assertSame(m, mark.getModule());

        String t = mark.toString();
        assertTrue(t.contains("student=" + st.toString()));
        assertTrue(t.contains("mark=95"));
        assertTrue(t.contains("module=" + m.toString()));
    }

    @Test
    public void setters_updateFields() {
        Student st = new Student(2, "Bob", LocalDate.of(1999, 2, 2), new Group(GroupName.MSIA));
        Module m = new Module(ModuleName.CRY, "Crypto", 30);
        Mark mark = new Mark(st, 88, m);

        Student st2 = new Student(3, "Carol", LocalDate.of(1998, 3, 3), new Group(GroupName.MSIR));
        Module m2 = new Module(ModuleName.GL, "Graphics", 25);

        mark.setStudent(st2);
        mark.setMark(77);
        mark.setModule(m2);

        assertSame(st2, mark.getStudent());
        assertEquals(Integer.valueOf(77), mark.getMark());
        assertSame(m2, mark.getModule());

        String t = mark.toString();
        assertTrue(t.contains("student=" + st2.toString()));
        assertTrue(t.contains("mark=77"));
        assertTrue(t.contains("module=" + m2.toString()));
    }

    @Test
    public void copyCtor_shallowCopy() {
        Student st = new Student(4, "Dave", LocalDate.of(1997, 4, 4), new Group(GroupName.MIAD));
        Module m = new Module(ModuleName.RI, "IR", 20);

        Mark original = new Mark(st, 70, m);
        Mark copy = new Mark(original);

        assertNotSame(original, copy);
        assertSame(original.getStudent(), copy.getStudent()); // shallow
        assertEquals(original.getMark(), copy.getMark());
        assertSame(original.getModule(), copy.getModule());

        original.setMark(99);
        assertEquals(Integer.valueOf(99), original.getMark());
        assertEquals(Integer.valueOf(70), copy.getMark()); 
    }
}
