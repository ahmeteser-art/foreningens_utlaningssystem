package repo;

import model.Equipment;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


public class InMemoryEquipment {

    private final List<Equipment> equipment = new ArrayList<>();

    public void addEquipment(Equipment equipment) {
        this.equipment.add(equipment);
    }

    public boolean removeEquipment(Equipment equipment) {
        return this.equipment.remove(equipment);
    }

    public void addAll(List<Equipment> equipments) {
        this.equipment.addAll(equipments);
    }

    public List<Equipment> getEquipment() {
        return List.copyOf(equipment);
    }
    public Optional<Equipment> findEquipmentByName(String name){
          return equipment.stream()
                  .filter(equipment1 -> equipment1.getName().equalsIgnoreCase(name))
                  .findFirst();
    }
}
