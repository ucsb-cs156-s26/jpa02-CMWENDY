package edu.ucsb.cs156.spring.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TeamTest {

    Team team;

    @BeforeEach
    public void setup() {
        team = new Team("test-team");    
    }

    @Test
    public void getName_returns_correct_name() {
       assert(team.getName().equals("test-team"));
    }

   
    // TODO: Add additional tests as needed to get to 100% jacoco line coverage, and
    // 100% mutation coverage (all mutants timed out or killed)

     @Test
    public void toString_returns_correct_string() {
        assertEquals("Team(name=test-team, members=[])", team.toString());
    }

    @Test
    public void equals_returns_true_for_same_object() {
        Team t = new Team("team1");
        assertTrue(t.equals(t));
    }

    @Test
    public void equals_returns_false_for_different_type() {
        Team t = new Team("team1");
        assertFalse(t.equals("not a team"));
}

    @Test
    public void equals_returns_true_for_same_name_and_members() {
        Team t1 = new Team("team1");
        t1.addMember("Wendy");

        Team t2 = new Team("team1");
        t2.addMember("Wendy");

        assertTrue(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_same_name_different_members() {
        Team t1 = new Team("team1");
        t1.addMember("Wendy");

        Team t2 = new Team("team1");
        t2.addMember("Other");

        assertFalse(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_different_name_same_members() {
        Team t1 = new Team("team1");
        t1.addMember("Wendy");

        Team t2 = new Team("team2");
        t2.addMember("Wendy");

        assertFalse(t1.equals(t2));
    }

    @Test
    public void equals_returns_false_for_different_name_and_members() {
        Team t1 = new Team("team1");
        t1.addMember("Wendy");

        Team t2 = new Team("team2");
        t2.addMember("Other");

        assertFalse(t1.equals(t2));
    }

    @Test
    public void hashCode_returns_same_value_for_equal_objects() {
        Team t1 = new Team();
        t1.setName("team1");
        t1.addMember("Wendy");

        Team t2 = new Team();
        t2.setName("team1");
        t2.addMember("Wendy");

        assertEquals(t1.hashCode(), t2.hashCode());
    }

    @Test
    public void hashCode_returns_expected_value_for_known_object() {
        Team t = new Team();
        t.setName("team1");
        t.addMember("Wendy");

        assertEquals(117149684, t.hashCode());
    }
}
