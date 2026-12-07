package accessory;

public class Armor extends BaseAccessory{
    private double defendBonus = 10;

    public double upDefend() {   // เปิดเผยแค่ค่าโบนัสของ armor ไม่ใช่ defend ของตัวละคร
        return defendBonus*this.level;
    }

    public Armor(String name){
        this.name=name;
        IO.println("This armor is : " + name + " > level : " + this.level);
        IO.println("");
    }
}
