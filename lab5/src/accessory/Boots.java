package accessory;

public class Boots extends BaseAccessory{
    private double speedBonus = 10;

    public double upSpeed() {   // เปิดเผยแค่ค่าโบนัสของ armor ไม่ใช่ defend ของตัวละคร
        return speedBonus*this.level;
    }

    public Boots(String name ){
        this.name=name;
        IO.println("This boots is : " + name + " > level : " + this.level);
        IO.println("");
    }
}
