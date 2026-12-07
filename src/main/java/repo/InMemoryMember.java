package repo;

import model.Equipment;
import model.Member;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InMemoryMember {

   private final List<Member> members = new ArrayList<>();

   public void addMember(Member member) {
        members.add(member);
    }
    public void addAll(List<Member> newMembers) {
        members.addAll(newMembers);
    }
    public List<Member> getMembers() {
        return List.copyOf(members);
    }
    public Optional<Member> findByMemberNumber(int memberNumber) {

        return members.stream()
                .filter(member -> member.getMemberNumber() == memberNumber)
                .findFirst();
    }
}
