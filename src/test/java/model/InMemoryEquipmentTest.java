package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repo.InMemoryEquipment;

public class InMemoryEquipmentTest {

    private InMemoryEquipment repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryEquipment();

        repository.addEquipment(new Equipment("Treadmill", "Cardio"));
}
    @Test
    void shouldFindExistingEquipment() {
      Assertions.assertTrue(repository.findEquipmentByName("Treadmill").isPresent());
      Assertions.assertEquals("Treadmill", repository.findEquipmentByName("Treadmill").get().getName());
    }
    @Test
    void shouldNotFindMissingEquipment() {
        Assertions.assertTrue(repository.findEquipmentByName("NonExistingEquipment").isEmpty());
    }
}
