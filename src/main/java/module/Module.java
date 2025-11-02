package module;

public class Module {
private ModuleName reference;
private String name;
private Integer numberHours;

	public Module() {
	}

    public Module(ModuleName reference, String name, Integer numberHours) {
        this.reference = reference;
        this.name = name;
        this.numberHours = numberHours;
    }
    
    public Module(Module original) {
		this.reference = original.reference;
		this.name = original.name;
		this.numberHours = original.numberHours;
    }

    @Override
    public String toString() {
        return "Module{" +
                "reference=" + reference +
                ", name='" + name + '\'' +
                ", numberHours=" + numberHours +
                '}';
    }
    
    public void setReference(ModuleName reference) {
		this.reference = reference;
	}

    public ModuleName getReference() {
        return reference;
    }
    
    public void setNumberHours(Integer numberHours) {
    	this.numberHours = numberHours;
    }

    public Integer getNumberHours() {
        return numberHours;
    }
    
    public void setName(String name) {
		this.name = name;
	}

    public String getName() {
        return name;
    }

}
