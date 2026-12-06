public class FirePokemon extends Pokemon {

    private int flameTemperature;
    private String fireAbility;

    public FirePokemon(String name, int level, int hp, String food, String sound,
                       int flameTemperature, String fireAbility) {
        super(name, level, hp, food, sound, "fire");
        this.flameTemperature = flameTemperature;
        this.fireAbility = fireAbility;
    }

    public int getFlameTemperature() {
        return flameTemperature;
    }

    public void setFlameTemperature(int flameTemperature) {
        this.flameTemperature = flameTemperature;
    }

    public String getFireAbility() {
        return fireAbility;
    }

    public void setFireAbility(String fireAbility) {
        this.fireAbility = fireAbility;
    }

    public void inferno() {
        System.out.println(getName() + " uses Inferno! The flames reach " + flameTemperature + " degrees!");
    }

    public void fireLash() {
        System.out.println(getName() + " uses Fire Lash with " + fireAbility + "!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " roars " + getSound() + " and sparks fly!");
    }
}