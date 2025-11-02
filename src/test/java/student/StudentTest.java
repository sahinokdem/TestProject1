package student;

import group.Group;
import group.GroupName;
import org.junit.Test;

import java.time.LocalDate;

import static org.junit.Assert.*;

public class StudentTest {

    @Test
    public void ctor_getters_toString() {
        Group g = new Group(GroupName.MIAD);
        LocalDate dob = LocalDate.of(2000, 1, 1);

        Student st = new Student(1, "Alice", dob, g);

        assertEquals(Integer.valueOf(1), st.getId());
        assertEquals("Alice", st.getFullName());
        assertEquals(dob, st.getDateBirth());
        assertSame(g, st.getGroup());

        String s = st.toString();
        assertTrue(s.contains("id=1"));
        assertTrue(s.contains("fullName='Alice'"));
        assertTrue(s.contains("dateBirth=2000-01-01"));
        assertTrue(s.contains(g.toString()));
    }

    @Test
    public void setters_updateFields() {
        Student st = new Student(2, "Bob", LocalDate.of(1999, 2, 2), new Group(GroupName.MSIA));

        st.setFullName("Bobby");
        st.setDateBirth(LocalDate.of(1998, 12, 31));
        Group g2 = new Group(GroupName.MSIR);
        st.setGroup(g2);

        assertEquals("Bobby", st.getFullName());
        assertEquals(LocalDate.of(1998, 12, 31), st.getDateBirth());
        assertSame(g2, st.getGroup());

        String s = st.toString();
        assertTrue(s.contains("fullName='Bobby'"));
        assertTrue(s.contains("1998-12-31"));
        assertTrue(s.contains(g2.toString()));
    }

    @Test
    public void copyCtor_shallowCopy() {
        Group g = new Group(GroupName.MIAD);
        Student original = new Student(3, "Carol", LocalDate.of(1998, 3, 3), g);

        Student copy = new Student(original);

        assertNotSame(original, copy);
        assertEquals(original.getId(), copy.getId());
        assertEquals(original.getFullName(), copy.getFullName());
        assertEquals(original.getDateBirth(), copy.getDateBirth());
        assertSame(original.getGroup(), copy.getGroup()); 

        original.setFullName("Caroline");
        original.setDateBirth(LocalDate.of(1997, 7, 7));
        Group newGroup = new Group(GroupName.MSIA);
        original.setGroup(newGroup);

        assertEquals("Caroline", original.getFullName());
        assertEquals(LocalDate.of(1997, 7, 7), original.getDateBirth());
        assertSame(newGroup, original.getGroup());

        assertEquals("Carol", copy.getFullName());
        assertEquals(LocalDate.of(1998, 3, 3), copy.getDateBirth());
        assertSame(g, copy.getGroup());
    }
}
