import accessory.Armor;
import accessory.Boots;
import character.Assassin;
import character.BaseCharacter;
import character.Knight;

public class Main {
    public static void main(String[] args){
        Knight Mile = new Knight("Mile");
        Assassin Pei = new Assassin("Pei");
        Armor Gold = new Armor("Gold");
        Boots Leather = new Boots("Leather");
        Armor iron = new Armor("iron");

        Pei.attack(Mile);
        Mile.attack(Pei);

        Pei.equipAccessory(Gold);
        Pei.equipAccessory(Leather);
        Pei.equipAccessory(iron);
        Pei.unEquipAccessory(Gold);
        Pei.unEquipAccessory(Gold);

        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);
        Pei.attack(Mile);

    }
}
