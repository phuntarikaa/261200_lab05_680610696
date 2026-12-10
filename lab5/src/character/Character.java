package character;

import accessory.BaseAccessory;
//Interface นี้กำหนดสัญญาของตัวละครทุกประเภท ได้แก่ การตรวจสอบสถานะตาย เลื่อนเลเวล โจมตี และสวมใส่/ถอดอุปกรณ์
public interface Character {
    /**
     * isDie(BaseCharacter myCharacter)
     * Preconditions: ไม่ต้องมีเงื่อนไขก่อนเรียกใช้ (เรียกตรวจสอบสถานะได้ตลอดเวลา)
     * Postconditions: คืนค่า true ถ้าตัวละครตายแล้ว ไม่เช่นนั้นคืนค่า false
     * Side Effects: ไม่มี
     */
    boolean isDie(BaseCharacter myCharacter);

    /**
     * levelUp(double exp)
     * Preconditions: exp ต้องไม่ติดลบ (exp >= 0) เพราะเป็นค่าประสบการณ์ที่เพิ่มเข้ามา
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ไม่มี (เป็นเพียงสัญญาที่คลาสลูกต้อง implement)
     */
    void levelUp(double exp);

    /**
     * attack(BaseCharacter enemy)
     * Preconditions: enemy ต้องไม่เป็น null (enemy != null) ต้องมีศัตรูให้โจมตี
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ไม่มี (เป็นเพียงสัญญาที่คลาสลูกต้อง implement)
     */
    void attack(BaseCharacter enemy);

    /**
     * equipAccessory(BaseAccessory item)
     * Preconditions: item ต้องไม่เป็น null (item != null) ต้องมีอุปกรณ์ที่จะสวมใส่
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ไม่มี (เป็นเพียงสัญญาที่คลาสลูกต้อง implement)
     */
    void equipAccessory(BaseAccessory item);

    /**
     * unEquipAccessory(BaseAccessory item)
     * Preconditions: item ต้องไม่เป็น null (item != null) ต้องมีอุปกรณ์ที่จะถอด
     * Postconditions: ไม่มีเพราะเป็น void
     * Side Effects: ไม่มี (เป็นเพียงสัญญาที่คลาสลูกต้อง implement)
     */
    void unEquipAccessory(BaseAccessory item);
}
