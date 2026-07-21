import java.util.Scanner;
import java.util.Random;

public class Battle {
    Scanner scan = new Scanner(System.in);
    private Random random = new Random();
    Character fighter1;
    Character fighter2;

    public Battle(Character fighter1, Character fighter2){
        this.fighter1 = fighter1;
        this.fighter2 = fighter2;
    }
    public  void startBattle(){
        while (fighter1.isAlive() && fighter2.isAlive()){
            display();
            System.out.println();

            System.out.println("Choose an Action: ");
            System.out.println("1: Attack");
            System.out.println("2: Special Attack");
            System.out.println("3: Heal");
            System.out.print("> ");

            int choice = scan.nextInt();

            switch (choice){
                case 1:
                    fighter1.attack(fighter2);
                    break;
                case 2:
                    fighter1.specialAttack(fighter2);
                    break;
                case 3:
                    fighter1.heal();
                    break;
                default:
                    System.out.println("Invalid Choice!");
                    continue;
            }
            if (fighter2.isAlive()){
                int comp = random.nextInt(2)+1;
                switch (comp){
                    case 1: 
                        fighter2.attack(fighter1);
                        break;
                    case 2:
                        fighter2.specialAttack(fighter1);
                        break;
                }
            }
        }
        System.out.println("===============================");
        System.out.println("Battle Finished!");
        System.out.println(winner() + " Wins");
        System.out.println("===============================");
    }  

    public void display(){
        System.out.println("================================================");
        System.out.println("                      BATTLE");
        System.out.println("     -------------------------------------");
        System.out.println("                A " + fighter2.name + " Appeared");
        System.out.println("================================================");
        System.out.println();
        
        System.out.printf("%-25s %s%n", fighter1.name, fighter2.name);
        System.out.println();

        System.out.printf(
            "HP: %-10s %3d%%    HP: %-10s %3d%%%n",
            fighter1.getHealthBar(),
            fighter1.health,
            fighter2.getHealthBar(),
            fighter2.health
        );
        System.out.printf(
            "MP: %-10s %3d%%    MP: %-10s %3d%%%n",
            fighter1.getPotionBar(),
            fighter1.potionLevel,
            fighter2.getPotionBar(),
            fighter2.potionLevel
        );
        System.out.println();
    }
    public String winner(){
        if (fighter1.isAlive()){
            return fighter1.name;
        }
        else{
            return fighter2.name;
        }
    }
}
