package character;
//อัศวินเน้นความทนทาน โดยแลกกับความเร็วที่ลดลง มี speedBonus = 5 (ใช้เป็นค่าหัก), defendBonus = 5 และ hpBonus = 10
public class Knight extends BaseCharacter{
    private int speedBonus = 5;
    private int defendBonus = 5;
    private double hpBonus = 10 ;

    /**
     * knightSpeed(int speed) (private)
     * Preconditions: speed ต้องไม่ติดลบ (speed >= 0)
     * Postconditions: คืนค่าความเร็วที่ปรับตามอาชีพ = (speed − speedBonus) × level (เช่น speed = 10, level 1 ได้ 5)
     * Side Effects: ไม่มี (คำนวณอย่างเดียว ไม่แก้ค่าฟิลด์ใด ๆ)
     */
    private int knightSpeed(int speed){
        return (speed-speedBonus)*this.level;
    }

    /**
     * knightDefend(double defend) (private)
     * Preconditions: defend ต้องไม่ติดลบ (defend >= 0)
     * Postconditions: คืนค่าป้องกันที่ปรับตามอาชีพ = (defend + defendBonus) × level (เช่น defend = 10, level 1 ได้ 15)
     * Side Effects: ไม่มี (คำนวณอย่างเดียว ไม่แก้ค่าฟิลด์ใด ๆ)
     */
    private double knightDefend(double defend){
        return (defend + defendBonus)*this.level;
    }

    /**
     * knightHP(double hp) (private)
     * Preconditions: hp ต้องมากกว่า 0 (hp > 0)
     * Postconditions: คืนค่า hp ที่ปรับตามอาชีพ = (hp + hpBonus) × level (เช่น hp = 100, level 1 ได้ 110)
     * Side Effects: ไม่มี (คำนวณอย่างเดียว ไม่แก้ค่าฟิลด์ใด ๆ)
     */
    private double knightHP(double hp){
        return (hp + hpBonus)*this.level;
    }

    /**
     *  Knight(String name)
     * Preconditions: name ต้องไม่เป็น null (name != null) ต้องตั้งชื่อตัวละครเสมอ
     * Postconditions: คืนค่าอ็อบเจกต์ Knight ที่สร้างขึ้นใหม่
     * Side Effects: เรียก super(name) แล้วปรับ runSpeed = (runSpeed − 5) × level, defend = (defend + 5) × level
     * และ hp = (hp + 10) × level (ที่ level 1 ได้ runSpeed = 5, defend = 15, hp = 110)
     * และแสดงค่า name, level, HP, Mana, Speed, Defend, Damage ทางหน้าจอ
     */
    public Knight(String name) {
        super(name);
        this.runSpeed = knightSpeed(this.runSpeed);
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

