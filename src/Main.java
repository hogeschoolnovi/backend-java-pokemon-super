public class Main {
    public static void main(String[] args) {

        // 1. Vier Pokémon van vier verschillende subklassen
        FirePokemon charmander = new FirePokemon("Charmander", 12, 39, "spicy berries", "Char char!", 800, "Blaze");
        WaterPokemon squirtle = new WaterPokemon("Squirtle", 8, 44, "seaweed", "Squirtle squirtle!", 120, "butterfly stroke");
        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", 9, 45, "sunlight", "Bulba bulba!", 50, "bulb");
        ElectricPokemon pikachu = new ElectricPokemon("Pikachu", 10, 35, "berries", "Pika pika!", 1000, "Static");

        // 2. Voorstellen: methodes uit Pokemon (soms overridden)
        System.out.println("--- Meet the Pokemon ---");
        charmander.speaks();
        squirtle.speaks();
        bulbasaur.eats();
        pikachu.eats();

        // 3. Types opvragen via de getter uit Pokemon
        System.out.println();
        System.out.println("--- Types ---");
        System.out.println(charmander.getName() + " is of type " + charmander.getType());
        System.out.println(squirtle.getName() + " is of type " + squirtle.getType());
        System.out.println(bulbasaur.getName() + " is of type " + bulbasaur.getType());
        System.out.println(pikachu.getName() + " is of type " + pikachu.getType());

        // 4. Aanvallen: methodes die alleen in de subklasse bestaan
        System.out.println();
        System.out.println("--- Battle ---");
        charmander.inferno();
        squirtle.hydroPump();
        charmander.setHp(charmander.getHp() - 20);
        System.out.println(charmander.getName() + " has " + charmander.getHp() + " hp left");

        bulbasaur.leafStorm();
        squirtle.setHp(squirtle.getHp() - 15);
        System.out.println(squirtle.getName() + " has " + squirtle.getHp() + " hp left");

        pikachu.thunderPunch();
        bulbasaur.setHp(bulbasaur.getHp() - 25);
        System.out.println(bulbasaur.getName() + " has " + bulbasaur.getHp() + " hp left");

        // 5. Level up via een setter
        System.out.println();
        pikachu.setLevel(pikachu.getLevel() + 1);
        System.out.println(pikachu.getName() + " grew to level " + pikachu.getLevel() + "!");
    }
}