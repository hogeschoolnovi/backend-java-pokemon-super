public class FireWaterPokemon extends Pokemon implements FireType, WaterType {
    private int flameIntensity;
    private int swimSpeed;

    public FireWaterPokemon(String name, int hp, int flameIntensity, int swimSpeed) {
        super(name, hp);
        this.flameIntensity = flameIntensity;
        this.swimSpeed = swimSpeed;
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " sist en spettert tegelijk!");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " valt aan met vuurkracht " + flameIntensity + " en waterkracht " + swimSpeed + "!");
    }

    @Override
    public void specialMove() {
        flameThrower();
        hydroPump();
    }

    @Override
    public void flameThrower() {
        System.out.println(getName() + " spuwt een hete vuurstraal (" + flameIntensity + ")!");
    }

    @Override
    public void hydroPump() {
        System.out.println(getName() + " spuit een krachtige waterstraal (" + swimSpeed + ")!");
    }
}