package character;

import accessory.BaseAccessory;

public interface Character {
    boolean isDie(BaseCharacter myCharacter);
    void levelUp(double exp);
    void attack(BaseCharacter enemy);
    void equipAccessory(BaseAccessory item);
    void unEquipAccessory(BaseAccessory item);
}
