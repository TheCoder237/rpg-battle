public class Enemy extends Character {
    String type;

    public Enemy(String type){
        super(type);
        this.type = type;

        switch(type){
            case "Goblin":
                this.maxHealth = 10;
                this.health = maxHealth;
                this.strength = 20;
                this.potionLevel = 40;
                break;

            case "Orc":
                this.maxHealth = 67;
                this.health = maxHealth;
                this.strength = 45;
                this.potionLevel = 60;
                break;

            case "Troll":
                this.maxHealth = 161;
                this.health = maxHealth;
                this.strength = 32;
                this.potionLevel = 30;
                break;

            case "Zombie":
                this.maxHealth = 34;
                this.health = maxHealth;
                this.strength = 25;
                this.potionLevel = 10;
                break;

            case "Spider":
                this.maxHealth = 28;
                this.health = maxHealth;
                this.strength = 35;
                this.potionLevel = 60;
                break;

            case "Diablo":
                this.maxHealth = 565;
                this.health = maxHealth;
                this.strength = 80;
                this.potionLevel = 100;
                break;

            case "Vampire":
                this.maxHealth = 120;
                this.health = maxHealth;
                this.strength = 15;
                this.potionLevel = 50;
                break;
            default:
                System.out.println("Unknown enemy type.");
                break;
        }
    } 
}
