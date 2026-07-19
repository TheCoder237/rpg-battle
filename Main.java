public class Main {
    public static void main(String[] args){

        Player player = new Player("Dave");
        Enemy enemy = new Enemy("Boris", "Vampire");
        Battle battle = new Battle(player, enemy);

        battle.startBattle();
    }
}
