package teacher;

import group.Group;
import module.Module;

import java.util.List;

public class Teacher {
    private Integer id;
    private String fullName;
    private Grade grade;
    private List<Module> listModules;
    private List<Group> listGroup;

    public Teacher(Integer id, String fullName,
                   Grade grade, List<Module> listModules, List<Group> listGroups) {
        this.id = id;
        this.fullName = fullName;
        this.grade = grade;
        this.listModules = listModules;
        this.listGroup = listGroups;
    }
    
    public Teacher(Teacher original) {
		this.id = original.id;
		this.fullName = original.fullName;
		this.grade = original.grade;
		this.listModules = original.listModules;
		this.listGroup = original.listGroup;
	}
    
    
    public Integer getId() {
		return id;
	}
    
    public void setFullName(String fullName) {
		this.fullName = fullName;
	}
    
    public String getFullName() {
    			return fullName;
    }
    
    public void setGrade(Grade grade) {
    			this.grade = grade;
    }
    
    public Grade getGrade() {
		return grade;
	}
    
    public void setListModules(List<Module> listModules) {
    			this.listModules = listModules;
    }
    
    public List<Module> getListModules() {
    			return listModules;
    }

    public void setListGroup(List<Group> listGroup) {
				this.listGroup = listGroup;
	}
    public List<Group> getListGroup() {
    					return listGroup;
    }
    
    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", grade=" + grade +
                ", listModules=" + listModules +
                ", listGroup=" + listGroup +
                '}';
    }
}
