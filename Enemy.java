public class Enemy extends Character {
    String type;

    public Enemy(String name, String type){
        super(name);
        this.type = type;
        this.maxHealth = 120;
        this.health = maxHealth;
        this.strength = 10;
        this.potionLevel = 50;
    }
    
}
