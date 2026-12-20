package adventure;

import java.util.Random;

public class NPC {

    private int hitPoints;
    private int strength;
    private int dexterity;
    private int intelligence;

    public NPC(Random random) {

        int roll = random.nextInt(6) + 1;

        hitPoints = roll;
        strength = roll * 2;
        dexterity = roll * 2;
        intelligence = roll * 2;
    }

    public int getHitPoints() {
        return hitPoints;
    }

    public int getStrength() {
        return strength;
    }

    public int getDexterity() {
        return dexterity;
    }

    public int getIntelligence() {
        return intelligence;
    }
}
