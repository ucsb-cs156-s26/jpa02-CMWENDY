package edu.ucsb.cs156.spring.hello;

/**
 * A class with static methods to provide information about the developer.
 */

public class Developer {

    // This class is not meant to be instantiated
    // so we make the constructor private

    private Developer() {}
    
    /**
     * Get the name of the developer
     */

    public static String getName() {
        return "Wendy Contreras Martinez";
    }

    /**
     * Get the github id of the developer
     * @return github id of the developer
     */

    public static String getGithubId() {
        return "CMWENDY";
    }

    /**
     * Get the developers team
     * @return developers team as a Java object
     */
    
    public static Team getTeam() {
        Team team = new Team("s26-08");
        team.addMember("Wendy");
        team.addMember("Anjali");
        team.addMember("Ria");
        team.addMember("Christian");
        team.addMember("Matthew");
        team.addMember("Taedon");
        return team;
    }
}
