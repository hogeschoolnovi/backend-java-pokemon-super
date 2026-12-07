public class WaterPokemon extends Pokemon {
    private int swimSpeed;
    private String hydroMove;

    public WaterPokemon(String name, int hp, int swimSpeed, String hydroMove) {
        super(name, hp);
        this.swimSpeed = swimSpeed;
        this.hydroMove = hydroMove;
    }

    public void hydroPump() {
        System.out.println(getName() + " vuurt een krachtige " + hydroMove + " af!");
    }

    public void surf() {
        System.out.println(getName() + " surft op een golf met snelheid " + swimSpeed + "!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " roept: Squirt-squirt!");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " valt aan met zwemsnelheid " + swimSpeed + " en " + hydroMove + "!");
    }

    @Override
    public void specialMove() {
        System.out.println(getName() + " voert " + hydroMove + " uit met snelheid " + swimSpeed + "!");
    }

    public int getSwimSpeed() {
        return swimSpeed;
    }

    public void setSwimSpeed(int swimSpeed) {
        this.swimSpeed = swimSpeed;
    }

    public String getHydroMove() {
        return hydroMove;
    }

    public void setHydroMove(String hydroMove) {
        this.hydroMove = hydroMove;
    }
}
