package character;
//นักฆ่าเน้นความเร็วและพลังโจมตี โดยมี speedBonus = 5 และ damageBonus = 5
public class Assassin extends BaseCharacter{
    private int speedBonus = 5;
    private int damageBonus = 5;

    /**
     * assassinSpeed(int speed) (private)
     * Preconditions: speed ต้องไม่ติดลบ (speed >= 0)
     * Postconditions: คืนค่าความเร็วที่ปรับตามอาชีพ = (speed + speedBonus) × level (เช่น speed = 10, level 1 ได้ 15)
     * Side Effects: ไม่มี (คำนวณอย่างเดียว ไม่แก้ค่าฟิลด์ใด ๆ)
     */
    private int assassinSpeed(int speed){
        return  (speed+speedBonus)*this.level;
    }

    /**
     * assassinDamage(double damage) (private)
     * Preconditions: damage ต้องไม่ติดลบ (damage >= 0)
     * Postconditions: คืนค่าพลังโจมตีที่ปรับตามอาชีพ = (damage + damageBonus) × level (เช่น damage = 20, level 1 ได้ 25)
     * Side Effects: ไม่มี (คำนวณอย่างเดียว ไม่แก้ค่าฟิลด์ใด ๆ)
     */
    private double assassinDamage(double damage){
        return (damage+damageBonus)*this.level;
    }

    /**
     * Assassin(String name)
     * Preconditions: name ต้องไม่เป็น null (name != null) ต้องตั้งชื่อตัวละครเสมอ
     * Postconditions: คืนค่าอ็อบเจกต์ Assassin ที่สร้างขึ้นใหม่
     * Side Effects: เรียก super(name) แล้วปรับ runSpeed = (runSpeed + 5) × level และ damage = (damage + 5) × level (ที่ level 1 ได้ runSpeed = 15, damage = 25)
     * และแสดงค่า name, level, HP, Mana, Speed, Defend, Damage ทางหน้าจอ
     */
    public Assassin(String name) {
        super(name);
        this.runSpeed = assassinSpeed(this.runSpeed);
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
