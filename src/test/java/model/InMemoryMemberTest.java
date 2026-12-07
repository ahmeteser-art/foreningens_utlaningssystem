package model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import repo.InMemoryMember;

public class InMemoryMemberTest {

    private InMemoryMember repository;

    @BeforeEach
    public void setUp() {
        repository = new InMemoryMember();

        repository.addMember(new Member("Alice", 1));

    }

    @Test
    void shouldFindExistingMember() {
        boolean found = repository.findByMemberNumber(1).isPresent();
        Assertions.assertTrue(found);
        Assertions.assertEquals("Alice", repository.findByMemberNumber(1).get().getName());
    }

    @Test
    void shouldNotFindMissingMember(){
        repository.findByMemberNumber(999).isEmpty();
        Assertions.assertTrue(repository.findByMemberNumber(999).isEmpty());
    }


    }
