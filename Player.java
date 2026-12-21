
package adventure;

public class Player {

    private int hitPoints = 20;
    private int strength;
    private int dexterity;
    private int intelligence;
    private int totalGold = 0;

    public Player() {

        strength = rollStat();
        dexterity = rollStat();
        intelligence = rollStat();
    }

    private int rollStat() {

        int roll1 = (int)(Math.random() * 6) + 1;
        int roll2 = (int)(Math.random() * 6) + 1;
        int roll3 = (int)(Math.random() * 6) + 1;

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

    public void takeDamage(int damage) {

        hitPoints = hitPoints - damage;

        if (hitPoints < 0) {
            hitPoints = 0;
        }
    }

    public void addGold(int amount) {

        totalGold = totalGold + amount;
    }

    public void restoreHealth() {

        hitPoints = 20;
    }
}
