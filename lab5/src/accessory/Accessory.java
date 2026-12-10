package accessory;
//Interface นี้กำหนดสัญญาหลักของอุปกรณ์เสริมไว้เพียงเมธอดเดียวคือ levelUp
public interface Accessory {
    /**
     *  levelUp(double exp)
     * • Preconditions: exp ต้องไม่ติดลบ (exp >= 0) เพราะเป็นค่าประสบการณ์ที่เพิ่มเข้ามา
     * • Postconditions: ไม่มีเพราะเป็น void
     * • Side Effects: ไม่มี (เป็นเพียงสัญญาที่คลาสลูกต้อง implement)
     */
    void levelUp(double exp);
}
