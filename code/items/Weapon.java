package code.items;
import code.charaters.*;

public class Weapon extends Item
{
    private int bonusDamege;

    //Constructor Method
    public Weapon(String name, int size, int durability, int bonusDamege)
    {
        super(name, size, durability);
        this.bonusDamege = bonusDamege;
    }

    //Weapon Methods
    public int WeaponDamege(Weapon weapon)
    {
        return PlayerCharacter.getAtk() + bonusDamege;
    }
}