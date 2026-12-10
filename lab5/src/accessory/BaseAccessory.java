package accessory;

//คลาสนี้เก็บพฤติกรรมร่วมของอุปกรณ์ทุกชนิด ได้แก่ เลเวล ค่าประสบการณ์ และความทนทาน
/**
 * BaseAccessory() (default constructor)
 * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (สร้างอ็อบเจกต์ได้ทันที)
 * Postconditions: คืนค่าอ็อบเจกต์ BaseAccessory ที่สร้างขึ้นใหม่
 * Side Effects: กำหนดค่าเริ่มต้นให้ฟิลด์ owner = null, name = "", level = 1, durability = 100, exp = 0
 */
public class BaseAccessory implements Accessory{
    public String owner = null;
    public String name = "";
    protected int level = 1 ;
    private double durability = 100 ;
    private double exp = 0;

    /**
     * showLevel()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกดูเลเวลได้ตลอดเวลา)
     * Postconditions: คืนค่า level ปัจจุบันของอุปกรณ์
     * Side Effects: ไม่มี
     */
    public int showLevel(){
        return level;
    }

    /**
     * levelUp(double exp)
     * Preconditions: exp ต้องไม่ติดลบ (exp >= 0) เพราะเป็นค่าประสบการณ์ที่เพิ่มเข้ามา
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: เพิ่มค่า exp สะสม และถ้า exp สะสม >= 100 จะเพิ่ม level ทีละ 1 พร้อมหัก exp ครั้งละ 100 (วนซ้ำจนกว่า exp < 100)
     * และแสดงข้อความ "ชื่ออุปกรณ์ level up : level" ทางหน้าจอทุกครั้งที่เลเวลเพิ่ม
     */
    public void levelUp(double exp) {
        this.exp += exp;
        while (this.exp >= 100) {
            level++;
            this.exp -= 100;
            IO.println(this.name + " level up : " + this.level);
        }
    }

    /**
     * upDefend()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกได้ตลอดเวลา)
     * Postconditions: คืนค่า 0 (ค่า default ที่คลาสลูกสามารถ override ได้)
     * Side Effects: ไม่มี
     */
    public double upDefend() {
        return 0;
    }

    /**
     * upSpeed()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกได้ตลอดเวลา)
     * Postconditions: คืนค่า 0 (ค่า default ที่คลาสลูกสามารถ override ได้)
     * Side Effects: ไม่มี
     */
    public double upSpeed() {
        return 0;
    }

    /**
     * reduceDurability(double amount)
     * Preconditions: amount ต้องไม่ติดลบ (amount >= 0) เพราะเป็นค่าความทนทานที่จะลดลง
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ลดค่า durability ลงตาม amount (โดยให้ durability >= 0 เสมอ)
     */
    public void reduceDurability(double amount) {
        durability -= amount;
        if (durability < 0) {
            durability = 0;
        }
    }

    /**
     * isBroken()
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกตรวจสอบได้ตลอดเวลา)
     * Postconditions: คืนค่า true ถ้า durability <= 0 ไม่เช่นนั้นคืนค่า false
     * Side Effects: ไม่มี
     */
    public boolean isBroken() {
        return durability <= 0;
    }
}