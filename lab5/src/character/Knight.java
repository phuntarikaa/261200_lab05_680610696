package character;

public class Knight extends BaseCharacter{
    private int speedBonus = 5;
    private int defendBonus = 5;
    private double hpBonus = 10 ;
    private int knightSpeed(int speed){
        return (speed-speedBonus)*this.level;
    }

    private double knightDefend(double defend){
        return (defend + defendBonus)*this.level;
    }

    private double knightHP(double hp){
        return (hp + hpBonus)*this.level;
    }

    public Knight(String name) {
        super(name);
        this.runSpeed = knightSpeed(this.runSpeed);// ปรับให้ตรงกับ constructor ของ BaseCharacter
        this.defend = knightDefend(this.defend);
        this.hp = knightHP(this.hp);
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

