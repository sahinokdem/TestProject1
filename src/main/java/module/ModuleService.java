package module;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ModuleService implements ModuleRepository {
    private final List<Module> listModules;

    public ModuleService() {
        this.listModules = new ArrayList<>();
    }

    @Override
    public void saveModule(ModuleName reference, String name, Integer numberHours) {
        Objects.requireNonNull(reference, "reference is null");
        Objects.requireNonNull(name, "name is null");
        Objects.requireNonNull(numberHours, "numberHours is null");
        if (numberHours < 0) {
            throw new IllegalArgumentException("numberHours must be >= 0");
        }

        Module module = new Module(reference, name, numberHours);
        listModules.add(module);
    }

    @Override
    public List<Module> allModules() {
        return listModules;
    }

    @Override
    public Module findByReference(String reference) {
        Objects.requireNonNull(reference, "reference is null");
        String ref = reference.trim();
        if (ref.isEmpty()) {
            throw new IllegalArgumentException("reference is blank");
        }

        Integer index = findIndex(ref);
        if (index != null) {
            return listModules.get(index);
        } else {
            return null; 
        }
    }

    private Integer findIndex(String reference) {
        for (int i = 0; i < listModules.size(); i++) {
            Module m = listModules.get(i);
            if (m.getReference().toString().equalsIgnoreCase(reference)) {
                return i;
            }
        }
        return null;
    }
}
