import model.Equipment;
import model.Member;
import repo.InMemoryEquipment;
import repo.InMemoryMember;

import java.util.List;

public class main {

    static void main() {

        InMemoryEquipment inMemoryEquipment = new InMemoryEquipment();
        InMemoryMember inMemoryMember = new InMemoryMember();

        Equipment equipment1 = new Equipment("Treadmill", "Cardio");
        Equipment equipment2 = new Equipment("Elliptical", "Cardio");
        Equipment equipment3 = new Equipment("Dumbbells", "Strength");
        Equipment equipment4 = new Equipment("Barbells", "Strength");
        Equipment equipment5 = new Equipment("Kettlebells", "Strength");

       inMemoryEquipment.addAll(List.of(equipment1, equipment2, equipment3, equipment4, equipment5));


        List<Equipment> equipmentList =
                inMemoryEquipment.getEquipment();

        //equipmentList.remove(0);UnsupportedOperationException
        //equipmentList.add(new Equipment("Rowing Machine", "Cardio")); //UnsupportedOperationException

        for (Equipment equipment : equipmentList) {
            IO.println(equipment.getDescription());

        }
        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");

        Member member1 = new Member("John Doe", 12345);
        Member member2 = new Member("John Doe2", 67890);
        Member member3 = new Member("John Doe3", 54321);
        Member member4 = new Member("John Doe4", 98765);

        inMemoryMember.addAll(List.of(member1, member2, member3, member4));

        for (Member member : inMemoryMember.getMembers()) {
            IO.println(member.getDescription());
        }


        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");
        IO.println("--------------------------------------------");

        IO.println("Before lending: " + equipment1.isAvailable());

        equipment1.lend();

        IO.println("After lending: " + equipment1.isAvailable());

        equipment1.returnItem();

        IO.println("After returning: " + equipment1.isAvailable());
    }


}

