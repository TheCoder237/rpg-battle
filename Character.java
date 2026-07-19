import java.util.Random;

public class Character {
    protected int strength;
    String name;
    protected int health;
    protected int maxHealth;
    protected int potionLevel;

    private Random random = new Random();
    
    public Character(String name){
        this.name = name;
    }

    public void showStats(){
        System.out.println("____________________________");
        System.out.println("Name: " + name);
        System.out.println("Health: " + health + " / " + maxHealth);
        System.out.println("Magic Potion: " + potionLevel + "%");
    }

    public void attack(Character target){
        int damage = random.nextInt(10) + 1;

        System.out.println(name + " attacks " + target.name);
        target.takeDamage(damage);
        System.out.println();
    }

    public void takeDamage(int damage){
        health -= damage;

        if (health < 0){
            health = 0;
        }

        System.out.println(name + " took " + damage + " damage!");
        System.out.println("Health: " + health);
    }

    public boolean isAlive(){
        return health >0;
    }
    
    public void specialAttack(Character target){
        if (potionLevel - 20 < 0){
            System.out.println("Not Enough Potion!");
        }
        else{
            potionLevel-= 20;
            int damage = random.nextInt(((strength * 2) - 10)+1) + 10;

            System.out.println(name + " uses Special Attack!");
            System.out.println("Damage: " + damage);

            target.takeDamage(damage);
        }
    }

    public void heal(){
        if (potionLevel < 10){
            System.out.println("Not Enough Potion!");
            return;
        }
        if (health == maxHealth){
            System.out.println("Already at full health!");
            return;
        }

        potionLevel -= 10;
        int healAmount = random.nextInt(40) + 1;
        health += healAmount;
        
        if (health > maxHealth){
            health = maxHealth;
        }

        System.out.println(name + " Healed for " + healAmount + " HP!");
    }
}
