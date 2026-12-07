package character;

import accessory.BaseAccessory;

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


    public boolean isDie(BaseCharacter myCharacter){
        return dead;
    }

    public void levelUp(double exp){
        this.exp += exp;          // เอา exp ที่ได้รับมาบวกเข้าสะสม
        if (this.exp >= 100) {
            level++;
            this.exp -= 100;      // หัก exp ที่ใช้อัปเลเวลแล้ว
            IO.println(this.name + " level up : " + this.level);
        }

    }

    public void attack(BaseCharacter enemy) {
        if (this.dead) {
            IO.println("You dead.");
            return;                       // ตายแล้วทำอะไรไม่ได้ / ตีคนตายไม่ได้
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

    public void equipAccessory(BaseAccessory item) {
        for (int i = 0; i < accessory.length; i++) {
            if (accessory[i] == null) {          // หาช่องว่างช่องแรก
                accessory[i] = item;
                this.defend += item.upDefend();
                this.runSpeed += item.upSpeed();
                item.owner = this.name;
                IO.println("You have : " + item.name);
                return;                          // ใส่แล้วจบเลย
            }
        }
        System.out.println("Bag full.");
    }

    public void unEquipAccessory(BaseAccessory item) {
        for (int i = 0; i < accessory.length; i++) {
            if (accessory[i] == item) {          // เทียบ object ตัวเดียวกัน
                accessory[i] = null;             // เคลียร์ช่อง
                this.defend -= item.upDefend();
                this.runSpeed -= item.upSpeed();
                IO.println("You drop : " + item.name);
                return;
            }
        }
        System.out.println("This item does not exist.");
    }

    public BaseCharacter(String name){
        this.name=name;
    }


}
