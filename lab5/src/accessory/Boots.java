package accessory;

public class Boots extends BaseAccessory{
    //รองเท้าเพิ่มค่าความเร็วตามเลเวล โดยมี speedBonus = 10 ต่อเลเวล
    private double speedBonus = 10;
    /**
     * upSpeed()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกได้ตลอดเวลา)
     * Postconditions: คืนค่าโบนัสความเร็ว = speedBonus × level (เช่น level 1 = 10, level 2 = 20)
     * Side Effects: ไม่มี
     */
    public double upSpeed() {
        return speedBonus*this.level;
    }

    /**
     * Boots(String name)
     * Preconditions: name ต้องไม่เป็น null (name != null) ต้องตั้งชื่ออุปกรณ์เสมอ
     * Postconditions: คืนค่าอ็อบเจกต์ Boots ที่สร้างขึ้นใหม่
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ name (speedBonus = 10, level = 1) และแสดงข้อความ "This boots is : name > level : 1" ทางหน้าจอ
     */
    public Boots(String name ){
        this.name=name;
        IO.println("This boots is : " + name + " > level : " + this.level);
        IO.println("");
    }
}
