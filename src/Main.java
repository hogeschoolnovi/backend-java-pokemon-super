public class Main {
    public static void main(String[] args) {
        Pokemon pikachu = new Pokemon("Pikachu", 10, 35, "berries", "Pika pika!", "electric");

        pikachu.eats();
        pikachu.speaks();

        System.out.println(pikachu.getName() + " has " + pikachu.getHp() + " hp");

        pikachu.setHp(20);
        System.out.println(pikachu.getName() + " now has " + pikachu.getHp() + " hp");
    }
}
