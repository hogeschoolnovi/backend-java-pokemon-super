public class GrassPokemon extends Pokemon {

    private int leafCount;
    private String plantType;

    public GrassPokemon(String name, int level, int hp, String food, String sound, int leafCount, String plantType) {
        super(name, level, hp, food, sound, "grass");
        this.leafCount = leafCount;
        this.plantType = plantType;
    }

    public int getLeafCount() {
        return leafCount;
    }

    public void setLeafCount(int leafCount) {
        this.leafCount = leafCount;
    }

    public String getPlantType() {
        return plantType;
    }

    public void setPlantType(String plantType) {
        this.plantType = plantType;
    }

    public void leafStorm() {
        System.out.println(getName() + " uses Leafstorm with " + leafCount + " leaves!" );
    }

    public void solarBeam() {
        System.out.println(getName() + " uses Solarbeam, powered by its " + plantType + "!" );
    }

    @Override
    public void eats() {
        System.out.println(getName() + " soaks up the sun and eats " + getFood());
    }
}
