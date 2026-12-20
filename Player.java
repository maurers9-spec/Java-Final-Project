package adventure;

import java.util.Random;

public class Player {

    private int hitPoints = 20;
    private int strength;
    private int dexterity;
    private int intelligence;
    private int totalGold = 0;

    public Player(Random random) {
        strength = rollStat(random);
        dexterity = rollStat(random);
        intelligence = rollStat(random);
    }

    private int rollStat(Random random) {

        int roll1 = random.nextInt(6) + 1;
        int roll2 = random.nextInt(6) + 1;
        int roll3 = random.nextInt(6) + 1;

        return roll1 + roll2 + roll3;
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

    public int getTotalGold() {
        return totalGold;
    }
}
