public class Main {
    public static void main(String[] args) {

        GrassPokemon bulbasaur = new GrassPokemon("Bulbasaur", 9, 45, "sunlight", "Bulba bulba!", 50, "bulb");

        bulbasaur.eats();
        bulbasaur.speaks();
        bulbasaur.leafStorm();
        bulbasaur.solarBeam();
        System.out.println(bulbasaur.getName() + " is of type " + bulbasaur.getType());
    }
}
