public class WaterPokemon extends Pokemon {

    private int waterPressure;
    private String swimStyle;

    public WaterPokemon(String name, int level, int hp, String food, String sound, int waterPressure, String swimStyle) {
        super(name, level, hp, food, sound, "water");
        this.waterPressure = waterPressure;
        this.swimStyle = swimStyle;
    }

    public int getWaterPressure() {
        return waterPressure;
    }

    public void setWaterPressure(int waterPressure) {
        this.waterPressure = waterPressure;
    }

    public String getSwimStyle() {
        return swimStyle;
    }

    public void setSwimStyle(String swimStyle) {
        this.swimStyle = swimStyle;
    }

    public void surf() {
        System.out.println(getName() + " uses Surf with a " + swimStyle + "!");
    }

    public void hydroPump() {
        System.out.println(getName() + " uses Hydro Pump with a pressure of " + waterPressure + " bar!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " splashes and says " + getSound());
    }
}