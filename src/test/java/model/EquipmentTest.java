package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
//materiel
public class EquipmentTest {

    @Test
    public void newEquipmentShouldBeAvailable() {
        Equipment equipment = new Equipment("Treadmill", "Cardio");
        Assertions.assertTrue(equipment.isAvailable());
    }
    @Test
    public void lentEquipmentShouldNotBeAvailable() {
        Equipment equipment = new Equipment("Treadmill", "Cardio");
        equipment.lend();
        Assertions.assertFalse(equipment.isAvailable());
    }
    @Test
    public void returnedEquipmentShouldBeAvailableAgain() {
        Equipment equipment = new Equipment("Treadmill", "Cardio");
        equipment.lend();
        equipment.returnItem();
        Assertions.assertTrue(equipment.isAvailable());
    }

}
