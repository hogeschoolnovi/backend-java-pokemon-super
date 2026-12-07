public class ElectricPokemon extends Pokemon {
    private int voltage;
    private String electricMove;

    public ElectricPokemon(String name, int hp, int voltage, String electricMove) {
        super(name, hp);
        this.voltage = voltage;
        this.electricMove = electricMove;
    }

    public void thunder() {
        System.out.println(getName() + " roept een blikseminslag op van " + voltage + "V!");
    }

    public void electroBall() {
        System.out.println(getName() + " gooit een " + electricMove + "!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " zegt: Pika-pika!");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " valt aan met " + voltage + "V en " + electricMove + "!");
    }

    @Override
    public void specialMove() {
        System.out.println(getName() + " laadt " + electricMove + " op met " + voltage + "V!");
    }

    public int getVoltage() {
        return voltage;
    }

    public void setVoltage(int voltage) {
        this.voltage = voltage;
    }

    public String getElectricMove() {
        return electricMove;
    }

    public void setElectricMove(String electricMove) {
        this.electricMove = electricMove;
    }
}
