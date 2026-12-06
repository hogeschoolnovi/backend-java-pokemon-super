public class ElectricPokemon extends Pokemon {

    private int voltage;
    private String chargeMove;

    public ElectricPokemon(String name, int level, int hp, String food, String sound, int voltage, String chargeMove) {
        super(name, level, hp, food, sound, "electric");
        this.voltage = voltage;
        this.chargeMove = chargeMove;
    }

    public int getVoltage() {
        return voltage;
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public String getChargeMove() {
        return chargeMove;
    }

    public void setChargeMove(String chargeMove) {
        this.chargeMove = chargeMove;
    }

    public void thunderPunch() {
        System.out.println(getName() + " uses Thunder Punch with " + voltage + " volts!");
    }

    public void voltTackle() {
        System.out.println(getName() + " charges up " + chargeMove + " and uses Volt Tackle!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " crackles " + getSound() + " with sparks!");
    }
}
