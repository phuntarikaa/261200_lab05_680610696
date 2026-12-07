package accessory;

import character.BaseCharacter;

public class BaseAccessory implements Accessory{
    public String owner = null;
    public String name = "";
    protected int level = 1 ;
    private double durability = 100 ;
    private double exp = 0;

    public int showLevel(){
        return level;
    }

    public void levelUp(double exp) {
        this.exp += exp;
        while (this.exp >= 100) {
            level++;
            this.exp -= 100;
            IO.println(this.name + " level up : " + this.level);
        }
    }

    public double upDefend() {
        return 0;
    }

    public double upSpeed() {
        return 0;
    }

    public void reduceDurability(double amount) {
        durability -= amount;
        if (durability < 0) {
            durability = 0;
        }
    }

    public boolean isBroken() {
        return durability <= 0;
    }
}