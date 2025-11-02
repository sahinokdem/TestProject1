package student;

import group.Group;
import group.GroupService;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StudentService implements StudentRepository {

    private final List<Student> listStudent;
    private final GroupService groupService;
    
    public StudentService() {
		this(new GroupService());
	}
    
    public StudentService(GroupService groupService) {
        validateNotNull(groupService, "groupService");
        this.groupService = groupService;
        this.listStudent = new ArrayList<>();
    }

    @Override
    public void saveStudent(Integer id, String fullName, LocalDate dateOfBirth, Group group) {
        validateNotNull(id, "id");
        validateNotNull(fullName, "fullName");
        validateNotNull(dateOfBirth, "dateOfBirth");
        validateNotNull(group, "group");

        
        if (indexById(id) != -1)
            throw new IllegalArgumentException("Duplicate student id: " + id);

        listStudent.add(new Student(id, fullName, dateOfBirth, group));
        notifyGroups();
    }

    @Override
    public void deleteStudent(Integer idStudent) {
        validateNotNull(idStudent, "id");

        int idx = indexById(idStudent);
        if (idx < 0) throw new IllegalArgumentException("No student with id: " + idStudent);

        listStudent.remove(idx);
        notifyGroups();
    }

    @Override
    public Student findById(Integer id) {
        validateNotNull(id, "id");

        int idx = indexById(id);
        if (idx < 0) throw new IllegalArgumentException("No student with id: " + id);

        return listStudent.get(idx);
    }

    @Override
    public void updateStudent(Integer id, String fullName, LocalDate dateOfBirth, Group newGroup) {
        validateNotNull(id, "id");
        validateNotNull(fullName, "fullName");
        validateNotNull(dateOfBirth, "dateOfBirth");
        validateNotNull(newGroup, "group");

        int idx = indexById(id);
        if (idx < 0) throw new IllegalArgumentException("No student with id: " + id);

        Student s = listStudent.get(idx);
        Group oldGroup = s.getGroup();

        s.setFullName(fullName);
        s.setDateBirth(dateOfBirth);
        s.setGroup(newGroup);

        if (!newGroup.getReference().equals(oldGroup.getReference())) {
            notifyGroups();
        } 
    }

    @Override
    public List<Student> allStudents() {
        return new ArrayList<>(listStudent);
    }
    
    private int indexById(Integer id) {
        for (int i = 0; i < listStudent.size(); i++) {
            Student s = listStudent.get(i);
            if (id.equals(s.getId())) return i;
        }
        return -1;
    }

    private void notifyGroups() {
        groupService.updateNumberOfStudent(listStudent);
    }

    private void validateNotNull(Object value, String name) {
        if (value == null) throw new NullPointerException(name + " cannot be null");
    }
}
