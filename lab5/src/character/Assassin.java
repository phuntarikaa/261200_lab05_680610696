package character;

public class Assassin extends BaseCharacter{
    private int speedBonus = 5;
    private int damageBonus = 5;

    private int assassinSpeed(int speed){
        return  (speed+speedBonus)*this.level;
    }

    private double assassinDamage(double damage){
        return (damage+damageBonus)*this.level;
    }

    public Assassin(String name) {
        super(name);
        this.runSpeed = assassinSpeed(this.runSpeed);// ปรับให้ตรงกับ constructor ของ BaseCharacter
        this.damage = assassinDamage(this.damage);
        IO.println("this is : " + name);
        IO.println("Level : " + this.level );
        IO.println("HP : " + this.hp );
        IO.println("Mana :  " + this.mana );
        IO.println("Speed : " + this.runSpeed );
        IO.println("Defend : " + this.defend );
        IO.println("Damage : " + this.damage );
        IO.println("");
    }
}
