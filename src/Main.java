public class Main {
    public static void main(String[] args) {
        FirePokemon charmander = new FirePokemon("Charmander", 100, 85, "Fire Fang");
        WaterPokemon squirtle = new WaterPokemon("Squirtle", 110, 75, "Hydro Pump");
        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", 120, 80, "Leech Seed");
        ElectricPokemon pikachu = new ElectricPokemon("Pikachu", 95, 100000, "Electro Ball");

        // Methodes uit de superklasse Pokemon
        charmander.eats();
        squirtle.eats();
        System.out.println("Naam van bulbasaur: " + bulbasaur.getName());
        pikachu.setHp(105);
        System.out.println("Nieuwe HP van pikachu: " + pikachu.getHp());

        // Overridden speaks()-methodes en eigen methodes uit de subklassen
        charmander.speaks();
        charmander.flameThrower();
        charmander.fireLash();

        squirtle.speaks();
        squirtle.hydroPump();
        squirtle.surf();

        bulbasaur.speaks();
        bulbasaur.leafStorm();
        bulbasaur.leechSeed();

        pikachu.speaks();
        pikachu.thunder();
        pikachu.electroBall();

        FireWaterPokemon volcanion = new FireWaterPokemon("Volcanion", 140, 95, 80);
        volcanion.speaks();
        volcanion.attack();
        volcanion.specialMove();
    }
}
