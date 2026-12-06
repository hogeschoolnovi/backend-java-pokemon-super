public class Main {
    public static void main(String[] args) {

        FirePokemon charmander = new FirePokemon("Charmander", 12, 39, "spicy berries", "Char char!", 800, "Blaze");

        charmander.eats();       // geërfd van Pokemon
        charmander.speaks();     // overridden in FirePokemon
        charmander.inferno();
        charmander.fireLash();
        System.out.println(charmander.getName() + " is of type " + charmander.getType());
    }
}
