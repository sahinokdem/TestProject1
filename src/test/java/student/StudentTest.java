package student;

import group.Group;
import group.GroupName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    @Test
    void ctorParam_getters_toString() {
        Group g = new Group(GroupName.MIAD);
        Student s = new Student(1, "Alice", LocalDate.of(2000, 1, 2), g);

        assertEquals(1, s.getId());
        assertEquals("Alice", s.getFullName());
        assertEquals(LocalDate.of(2000, 1, 2), s.getDateBirth());
        assertSame(g, s.getGroup());

        String t = s.toString();
        assertTrue(t.contains("id=1"));
        assertTrue(t.contains("fullName='Alice'"));
        assertTrue(t.contains("dateBirth=2000-01-02"));
        assertTrue(t.contains("group=" + g.toString()));
    }

    @Test
    void noArgCtor_setters_getters_toString() {
        Student s = new Student();
        Group g = new Group(GroupName.MSIR);

        s.setId(1);
        s.setFullName("Bob");
        s.setDateBirth(LocalDate.of(2001, 5, 6));
        s.setGroup(g);

        assertEquals(1, s.getId());
        assertEquals("Bob", s.getFullName());
        assertEquals(LocalDate.of(2001, 5, 6), s.getDateBirth());
        assertSame(g, s.getGroup());

        String t = s.toString();
        assertTrue(t.contains("id=1"));
        assertTrue(t.contains("fullName='Bob'"));
        assertTrue(t.contains("dateBirth=2001-05-06"));
        assertTrue(t.contains("group=" + g.toString()));
    }

    @Test
    void copyCtor_shallowCopy_semantics() {
        Group g1 = new Group(GroupName.MIAD);
        Student original = new Student(42, "Carol", LocalDate.of(1998, 3, 4), g1);

        Student copy = new Student(original);

        assertNotSame(original, copy);

        assertEquals(original.getId(), copy.getId());
        assertEquals(original.getFullName(), copy.getFullName());
        assertEquals(original.getDateBirth(), copy.getDateBirth());
        assertSame(original.getGroup(), copy.getGroup()); 
        
        Group g2 = new Group(GroupName.MSIA);
        original.setFullName("Caroline");
        original.setDateBirth(LocalDate.of(1999, 7, 8));
        original.setGroup(g2);

        assertEquals("Caroline", original.getFullName());
        assertEquals(LocalDate.of(1999, 7, 8), original.getDateBirth());
        assertSame(g2, original.getGroup());

        assertEquals("Carol", copy.getFullName());
        assertEquals(LocalDate.of(1998, 3, 4), copy.getDateBirth());
        assertNotSame(original.getGroup(), copy.getGroup());
    }
}
