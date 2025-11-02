package mark;

import student.Student;
import module.Module;
public class Mark {
    private Student student;
    private Integer mark;
    private Module module;

    public Mark(Student student, Integer mark, Module module) {
        this.student = student;
        this.mark = mark;
        this.module = module;
    }
    
    public Mark(Mark original) {
		this.student = original.student;
		this.mark = original.mark;
		this.module = original.module;
	}
    
    public void setModule(Module module) {
    			this.module = module;
    }

    public Module getModule() {
        return module;
    }
    
    public void setStudent(Student student) {
    			this.student = student;
    }

    public Student getStudent() {
        return student;
    }
    
    public void setMark(Integer mark) {
				this.mark = mark;
	}

    public Integer getMark() {
        return mark;
    }

    @Override
    public String toString() {
        return "Mark{" +
                "student=" + student +
                ", mark=" + mark +
                ", module=" + module +
                '}';
    }
}
