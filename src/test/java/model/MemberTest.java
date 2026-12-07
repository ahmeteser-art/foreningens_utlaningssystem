package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class MemberTest {

    @Test
    public void newMemberShouldBeAvailable() {
        Member member = new Member("Alice", 1);
        Assertions.assertTrue(member.isActive());
    }
    @Test
    public void MemberShouldNotBeCoorectOutput() {
        Member member = new Member("Alice", 1);
        Assertions.assertEquals("Member Name: Alice, Member Number: 1, Active: true", member.getDescription());
    }
    @Test
    public void MemberShouldBeSameName() {
        Member member = new Member("Alice", 1);
        Assertions.assertEquals("Alice", member.getName());
    }
    @Test
    public void MemberShouldNotBeSameName() {
        Member member = new Member("Alice", 1);
        Assertions.assertNotEquals("Bob", member.getName());
    }


}
