package character;

import accessory.BaseAccessory;
//คลาสนี้เก็บสถานะและพฤติกรรมร่วมของตัวละครทุกชนิด ค่าเริ่มต้นคือ level = 1, hp = 100, mana = 100, damage = 20, defend = 10, runSpeed = 10 และมีช่องอุปกรณ์ 2 ช่อง
public class BaseCharacter implements Character {
    public String name = "";
    protected BaseAccessory[] accessory = new BaseAccessory[2]; ;
    protected int level = 1 ;
    protected int runSpeed = 10 ;
    private boolean dead = false;
    protected double hp = 100 ;
    protected double mana = 100 ;
    protected double damage = 20 ;
    protected double defend = 10 ;
    protected double exp = 0;

    /**
     * isDie(BaseCharacter myCharacter)
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกตรวจสอบสถานะได้ตลอดเวลา)
     * Postconditions: คืนค่า dead ของตัวละครนี้ (true ถ้าตายแล้ว) โดยไม่ได้ใช้พารามิเตอร์ myCharacter
     * Side Effects: ไม่มี
     */
    public boolean isDie(BaseCharacter myCharacter){
        return dead;
    }

    /**
     *  levelUp(double exp)
     * Preconditions: exp ต้องไม่ติดลบ (exp >= 0) เพราะเป็นค่าประสบการณ์ที่เพิ่มเข้ามา
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: เพิ่มค่า exp สะสม และถ้า exp สะสม >= 100 จะเพิ่ม level 1 ครั้ง พร้อมหัก exp 100
     * และแสดงข้อความ "ชื่อตัวละคร level up : level" ทางหน้าจอ
     */
    public void levelUp(double exp){
        this.exp += exp;
        if (this.exp >= 100) {
            level++;
            this.exp -= 100;
            IO.println(this.name + " level up : " + this.level);
        }

    }

    /**
     * attack(BaseCharacter enemy)
     * Preconditions: enemy ต้องไม่เป็น null (enemy != null) ต้องมีศัตรูให้โจมตี
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects:
     *     ◦ ถ้าตัวละครตายแล้ว แสดง "You dead." แล้วจบการทำงาน
     *     ◦ ถ้าศัตรูตายแล้ว แสดง "Enemy dead." แล้วจบการทำงาน
     *     ◦ ถ้า mana == 0 แสดง "You don't have mana." แล้วจบการทำงาน
     *     ◦ ถ้าโจมตีได้ จะลด hp ของศัตรูลง (damage ของตัวเอง − defend ของศัตรู) และลด mana ของตัวเองลง 5
     *     ◦ ลดความทนทานของอุปกรณ์ทุกชิ้นของศัตรูลงเท่ากับ damage ถ้าชิ้นไหนพังจะถอดออกและแสดงข้อความว่าพัง
     *     ◦ ถ้า hp ของศัตรู <= 0 จะตั้ง hp = 0, dead = true, เรียก levelUp(10) ให้ตัวเอง, เพิ่ม mana 10 และเรียก levelUp(10) ให้อุปกรณ์ทุกชิ้นของตัวเอง
     *     ◦ แสดงค่า enemy hp, mana และ hp ทางหน้าจอ
     */
    public void attack(BaseCharacter enemy) {
        if (this.dead) {
            IO.println("You dead.");
            return;
        }else if (enemy.dead){
            IO.println("Enemy dead.");
            return;
        }
        if (this.mana == 0) {
            IO.println("You don't have mana.");
            return;
        }

        if(!enemy.dead){
            enemy.hp -= this.damage - enemy.defend;
            this.mana -= 5;
        }

        for (int i = 0; i < enemy.accessory.length; i++) {
            BaseAccessory item = enemy.accessory[i];
            if (item != null) {
                item.reduceDurability(this.damage);
                if (item.isBroken()) {
                    enemy.unEquipAccessory(item);
                    IO.println(item.name + "is broken.");
                }
            }
        }


        if (enemy.hp <= 0) {
            enemy.hp = 0;
            enemy.dead = true;
            this.levelUp(10);
            this.mana +=10;
            for (BaseAccessory item : this.accessory) {
                if (item != null) {
                    item.levelUp(10);
                }
            }
        }
        IO.println("enemy hp : " + enemy.hp);
        IO.println("mana : " + this.mana);
        IO.println("hp : " + this.hp);
        IO.println("");
    }

    /**
     * equipAccessory(BaseAccessory item)
     * Preconditions: item ต้องไม่เป็น null (item != null) ต้องมีอุปกรณ์ที่จะสวมใส่
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ใส่อุปกรณ์ในช่องว่างช่องแรก เพิ่มค่า defend ด้วย item.upDefend()
     * และ runSpeed ด้วย item.upSpeed() กำหนด item.owner = ชื่อตัวละคร และแสดง "You have : ชื่ออุปกรณ์"
     * ถ้าช่องเต็มทั้งหมดจะแสดง "Bag full." และไม่เปลี่ยนสถานะใด ๆ
     */
    public void equipAccessory(BaseAccessory item) {
        for (int i = 0; i < accessory.length; i++) {
            if (accessory[i] == null) {
                accessory[i] = item;
                this.defend += item.upDefend();
                this.runSpeed += item.upSpeed();
                item.owner = this.name;
                IO.println("You have : " + item.name);
                return;
            }
        }
        System.out.println("Bag full.");
    }

    /**
     * unEquipAccessory(BaseAccessory item)
     * Preconditions: item ต้องไม่เป็น null (item != null) ต้องมีอุปกรณ์ที่จะถอด
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ถ้าพบอุปกรณ์ในช่อง จะเคลียร์ช่องนั้น ลด defend ด้วย item.upDefend()
     * และ runSpeed ด้วย item.upSpeed() แล้วแสดง "You drop : ชื่ออุปกรณ์" ถ้าไม่พบจะแสดง "This item does not exist."
     * และไม่เปลี่ยนสถานะใด ๆ
     */
    public void unEquipAccessory(BaseAccessory item) {
        for (int i = 0; i < accessory.length; i++) {
            if (accessory[i] == item) {
                accessory[i] = null;
                this.defend -= item.upDefend();
                this.runSpeed -= item.upSpeed();
                IO.println("You drop : " + item.name);
                return;
            }
        }
        System.out.println("This item does not exist.");
    }

    /**
     * BaseCharacter(String name)
     * Preconditions: name ต้องไม่เป็น null (name != null) ต้องตั้งชื่อตัวละครเสมอ
     * Postconditions: คืนค่าอ็อบเจกต์ BaseCharacter ที่สร้างขึ้นใหม่
     * Side Effects: กำหนดค่า name และกำหนดค่าเริ่มต้นให้ฟิลด์ level = 1, runSpeed = 10, d
     * ead = false, hp = 100, mana = 100, damage = 20, defend = 10, exp = 0 พร้อมสร้างช่องอุปกรณ์ว่าง 2 ช่อง
     */
    public BaseCharacter(String name){
        this.name=name;
    }


}
