package code.characters;
import code.items.*;
import code.skills.*;

public class PlayerCharacter extends Character
{
    private Inventory playerInventory;

    //Constructor Method
    public PlayerCharacter(String name)
    {
        super(10, 2, 5, 4, name);
        this.playerInventory = new Inventory();
    }

    //PlayerCharacter Methods
    public boolean WeaponInUse()
    {
        if(playerInventory.EquipedWeapon != null)
        {
           this.atk = playerInventory.EquipedWeapon.WeaponDamege();
           return true; 
        }
        else
        {
            return false;
        }
        
    }
    public void UseSkill(Skill skill)
    {
        //do something
    }

    public void UseItem(Item item)
    {
        //do something
    }

}   