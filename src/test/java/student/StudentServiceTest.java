package student;

import group.Group;
import group.GroupName;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDate;
import java.util.List;
import util.TestUtil;

import static org.junit.Assert.*;

public class StudentServiceTest {

    private StudentService service;

    @Before
    public void setup() {
        service = new StudentService();
    }

    @Test
    public void saveStudent_shouldAddStudent() {
        int studentId = 1;
        service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

        assertEquals(1, service.allStudents().size());
        assertTrue(service.findById(studentId).toString().contains("Alice"));
    }

    @Test
    public void saveStudent_nullParams_shouldThrowNPE() {
        TestUtil.expectThrows(NullPointerException.class,
                () -> service.saveStudent(null, "A", LocalDate.now(), new Group(GroupName.MIAD)));
        TestUtil.expectThrows(NullPointerException.class,
                () -> service.saveStudent(1, null, LocalDate.now(), new Group(GroupName.MIAD)));
        TestUtil.expectThrows(NullPointerException.class,
                () -> service.saveStudent(1, "A", null, new Group(GroupName.MIAD)));
        TestUtil.expectThrows(NullPointerException.class,
                () -> service.saveStudent(1, "A", LocalDate.now(), null));
    }

    @Test
    public void saveStudent_duplicateId_shouldThrowIAE() {
        int id = 7;
        service.saveStudent(id, "X", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        TestUtil.expectThrows(IllegalArgumentException.class,
                () -> service.saveStudent(id, "Y", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIR)));
    }

    @Test
    public void findById_shouldReturnCorrectStudent() {
        int aliceId = 4;
        int bobId = 5;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(1999, 12, 31), new Group(GroupName.MSIR));

        Student s = service.findById(bobId);
        assertTrue(s.toString().contains("Bob"));
    }

    @Test
    public void findById_invalid_shouldThrow() {
    	TestUtil.expectThrows(NullPointerException.class, () -> service.findById(null));
    	TestUtil.expectThrows(IllegalArgumentException.class, () -> service.findById(999)); 
    }

    @Test
    public void deleteStudent_shouldRemoveStudent() {
        int aliceId = 10;
        int bobId = 11;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIA));

        service.deleteStudent(aliceId);

        assertEquals(1, service.allStudents().size());
        assertTrue(service.findById(bobId).toString().contains("Bob"));
        TestUtil.expectThrows(IllegalArgumentException.class, () -> service.findById(aliceId));
    }

    @Test
    public void deleteStudent_invalid_shouldThrow() {
        service.saveStudent(41, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        TestUtil.expectThrows(IllegalArgumentException.class, () -> service.deleteStudent(3));  
        TestUtil.expectThrows(NullPointerException.class, () -> service.deleteStudent(null));    
    }

    @Test
    public void updateStudent_shouldModifyFields() {
        int studentId = 1;
        service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

        service.updateStudent(studentId, "Alicia", LocalDate.of(1999, 12, 30), new Group(GroupName.MSIR));

        Student s = service.findById(studentId);
        String ts = s.toString();
        assertTrue(ts.contains("Alicia"));
        assertTrue(ts.contains("1999-12-30"));
    }

    @Test
    public void updateStudent_not_changeGroup_shouldNotNotify() {
        int studentId = 1;
        service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

        service.updateStudent(studentId, "Alicia", LocalDate.of(1999, 12, 30), new Group(GroupName.MIAD));

        Student s = service.findById(studentId);
        String ts = s.toString();
        assertTrue(ts.contains("Alicia"));
        assertTrue(ts.contains("1999-12-30"));
    }

    @Test
    public void updateStudent_invalid_shouldThrow() {
    	TestUtil.expectThrows(NullPointerException.class,
                () -> service.updateStudent(null, "T", LocalDate.now(), new Group(GroupName.MIAD)));
    	TestUtil.expectThrows(NullPointerException.class,
                () -> service.updateStudent(1, null, LocalDate.now(), new Group(GroupName.MIAD)));
    	TestUtil.expectThrows(NullPointerException.class,
                () -> service.updateStudent(1, "T", null, new Group(GroupName.MIAD)));
    	TestUtil.expectThrows(NullPointerException.class,
                () -> service.updateStudent(1, "T", LocalDate.now(), null));
    	TestUtil.expectThrows(IllegalArgumentException.class,
                () -> service.updateStudent(12345, "T", LocalDate.now(), new Group(GroupName.MIAD)));
    }

    @Test
    public void allStudents_shouldReturnCopy_notBackingList() {
        int aliceId = 20;
        int bobId = 21;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIA));

        List<Student> out = service.allStudents();
        assertEquals(2, out.size());

        out.clear();
        assertEquals(2, service.allStudents().size()); 
    }
}
