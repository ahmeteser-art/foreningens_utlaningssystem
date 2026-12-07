package service;

import model.Equipment;
import model.Member;
import repo.InMemoryEquipment;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class EquipmentService {

   InMemoryEquipment repository;

    public EquipmentService( InMemoryEquipment repository) {
        this.repository = repository;
    }
    // Sadece kullanılabilir ekipmanları getir
    public List<Equipment> getAvaliableEquipment() {
        return repository.getEquipment().stream()
                .filter(Equipment::isAvailable)
                .collect(Collectors.toList());
    }
    // Belirli kategorideki ekipmanları getir
    public List<Equipment> getEquipmentByCategory(String category) {
        return repository.getEquipment().stream()
                .filter(equipment -> equipment.getDescription().contains(category))
                .collect(Collectors.toList());
    }
}
