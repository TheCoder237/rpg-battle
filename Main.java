public class Main {
    public static void main(String[] args){

        Player player = new Player("Roberto");
        Enemy enemy = new Enemy("Vampire");
        Battle battle = new Battle(player, enemy);

        battle.startBattle();
    }
}
