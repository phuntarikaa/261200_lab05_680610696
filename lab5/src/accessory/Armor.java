package accessory;

public class Armor extends BaseAccessory{
    //เกราะเพิ่มค่าป้องกันตามเลเวล โดยมี defendBonus = 10 ต่อเลเวล
    private double defendBonus = 10;

    /**
     * upDefend()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกได้ตลอดเวลา)
     * Postconditions: คืนค่าโบนัสป้องกัน = defendBonus × level (เช่น level 1 = 10, level 2 = 20)
     * Side Effects: ไม่มี
     */
    public double upDefend() {
        return defendBonus*this.level;
    }

    /**
     * Armor(String name)
     * Preconditions: name ต้องไม่เป็น null (name != null) ต้องตั้งชื่ออุปกรณ์เสมอ
     * Postconditions: คืนค่าอ็อบเจกต์ Armor ที่สร้างขึ้นใหม่
     * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ name (defendBonus = 10, level = 1) และแสดงข้อความ "This armor is : name > level : 1" ทางหน้าจอ
     */
    public Armor(String name){
        this.name=name;
        IO.println("This armor is : " + name + " > level : " + this.level);
        IO.println("");
    }
}
