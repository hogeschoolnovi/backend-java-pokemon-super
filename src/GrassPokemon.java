public class GrassPokemon extends Pokemon {
    private int leafPower;
    private String natureMove;

    public GrassPokemon(String name, int hp, int leafPower, String natureMove) {
        super(name, hp);
        this.leafPower = leafPower;
        this.natureMove = natureMove;
    }

    public void leafStorm() {
        System.out.println(getName() + " ontketent een bladstorm met kracht " + leafPower + "!");
    }

    public void leechSeed() {
        System.out.println(getName() + " gebruikt " + natureMove + " om energie te verzamelen!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " zegt: Bulba-bulba!");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " valt aan met bladkracht " + leafPower + " en " + natureMove + "!");
    }

    @Override
    public void specialMove() {
        System.out.println(getName() + " gebruikt " + natureMove + " met bladkracht " + leafPower + "!");
    }

    public int getLeafPower() {
        return leafPower;
    }

    public void setLeafPower(int leafPower) {
        this.leafPower = leafPower;
    }

    public String getNatureMove() {
        return natureMove;
    }

    public void setNatureMove(String natureMove) {
        this.natureMove = natureMove;
    }
}
