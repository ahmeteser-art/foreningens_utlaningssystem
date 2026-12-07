package model;

public class Member {
    private String name;
    private final int memberNumber;
    private boolean active;

    public Member(String name, int memberNumber) {
        this.name = name;
        this.memberNumber = memberNumber;
        this.active = true;
    }

    public String getDescription() {
        return "Member Name: " + name + ", Member Number: " + memberNumber + ", Active: " + active;
    }

    public String getName() {
        return name;
    }

    public int getMemberNumber() {
        return memberNumber;
    }

    public boolean isActive() {
        return active;
    }
}
