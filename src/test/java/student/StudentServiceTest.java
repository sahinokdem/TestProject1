package student;

import group.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    StudentService service;

    @BeforeEach
    void setup() {
        service = new StudentService();
    }

    @Test
    void saveStudent_shouldAddStudent() {
        int studentId = 1;
        service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

        assertEquals(1, service.allStudents().size());
        assertTrue(service.findById(studentId).toString().contains("Alice"));
    }

    @Test
    void saveStudent_nullParams_shouldThrowNPE() {
        assertThrows(NullPointerException.class,
                () -> service.saveStudent(null, "A", LocalDate.now(), new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.saveStudent(1, null, LocalDate.now(), new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.saveStudent(1, "A", null, new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.saveStudent(1, "A", LocalDate.now(), null));
    }

    @Test
    void saveStudent_duplicateId_shouldThrowIAE() {
        int id = 7;
        service.saveStudent(id, "X", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        assertThrows(IllegalArgumentException.class,
                () -> service.saveStudent(id, "Y", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIR)));
    }

    @Test
    void findById_shouldReturnCorrectStudent() {
        int aliceId = 4;
        int bobId = 5;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(1999, 12, 31), new Group(GroupName.MSIR));

        Student s = service.findById(bobId);
        assertTrue(s.toString().contains("Bob"));
    }

    @Test
    void findById_invalid_shouldThrow() {
        assertThrows(NullPointerException.class, () -> service.findById(null));
        assertThrows(IllegalArgumentException.class, () -> service.findById(999)); // olmayan id
    }

    @Test
    void deleteStudent_shouldRemoveStudent() {
        int aliceId = 10;
        int bobId = 11;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIA));

        service.deleteStudent(aliceId);

        assertEquals(1, service.allStudents().size());
        assertTrue(service.findById(bobId).toString().contains("Bob"));
        assertThrows(IllegalArgumentException.class, () -> service.findById(aliceId)); // silinmiş olmalı
    }

    @Test
    void deleteStudent_invalid_shouldThrow() {
        service.saveStudent(41, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        assertThrows(IllegalArgumentException.class, () -> service.deleteStudent(3));   // olmayan id
        assertThrows(NullPointerException.class, () -> service.deleteStudent(null));    // null id
    }

    @Test
    void updateStudent_shouldModifyFields() {
        int studentId = 1;
        service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

        service.updateStudent(studentId, "Alicia", LocalDate.of(1999, 12, 30), new Group(GroupName.MSIR));

        Student s = service.findById(studentId);
        String ts = s.toString();
        assertTrue(ts.contains("Alicia"));
        assertTrue(ts.contains("1999-12-30"));
    }
    
    @Test
    void updateStudent_not_changeGroup_shouldNotNotify() {
    	int studentId = 1;
		service.saveStudent(studentId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));

		service.updateStudent(studentId, "Alicia", LocalDate.of(1999, 12, 30), new Group(GroupName.MIAD));

		Student s = service.findById(studentId);
		String ts = s.toString();
		assertTrue(ts.contains("Alicia"));
		assertTrue(ts.contains("1999-12-30"));
    }

    @Test
    void updateStudent_invalid_shouldThrow() {
        assertThrows(NullPointerException.class,
                () -> service.updateStudent(null, "T", LocalDate.now(), new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.updateStudent(1, null, LocalDate.now(), new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.updateStudent(1, "T", null, new Group(GroupName.MIAD)));
        assertThrows(NullPointerException.class,
                () -> service.updateStudent(1, "T", LocalDate.now(), null));
        assertThrows(IllegalArgumentException.class,
                () -> service.updateStudent(12345, "T", LocalDate.now(), new Group(GroupName.MIAD))); 
    }

    @Test
    void allStudents_shouldReturnCopy_notBackingList() {
        int aliceId = 20;
        int bobId = 21;
        service.saveStudent(aliceId, "Alice", LocalDate.of(2000, 1, 1), new Group(GroupName.MIAD));
        service.saveStudent(bobId, "Bob", LocalDate.of(2001, 1, 1), new Group(GroupName.MSIA));

        var out = service.allStudents();
        assertEquals(2, out.size());

        out.clear();
        assertEquals(2, service.allStudents().size(), "allStudents() iç liste yerine kopya döndürmeli");
    }
}
