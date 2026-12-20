
package adventure;

public class NPC {

    private int hitPoints;
    private int strength;
    private int dexterity;
    private int intelligence;

    public NPC() {

        int roll = (int)(Math.random() * 6) + 1;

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

    public void takeDamage(int damage) {

        hitPoints = hitPoints - damage;

        if (hitPoints < 0) {
            hitPoints = 0;
        }
    }
}
