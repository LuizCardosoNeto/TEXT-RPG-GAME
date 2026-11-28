package code.items;

public class Consumable extends Item
{
    public enum TypeConsumable
    {
        OFFENSIVE,
        DEFENSIVE,
        BUFF,
        DEBUFF_BRAKER,
        HEAL,
        POISON,
        ENERGY,
        FOOD,
        UTILITY,
        SPECIAL
    }
    public TypeConsumable typeConsumable;
    //Constructor Method
    public Consumable(String name, int size, int durability, String typeConsumable)
    {
        super(name, size, durability);
        this.typeConsumable = typeConsumable;
    }
    
}