public class FirePokemon extends Pokemon {
    private int flameIntensity;
    private String signatureMove;

    public FirePokemon(String name, int hp, int flameIntensity, String signatureMove) {
        super(name, hp);
        this.flameIntensity = flameIntensity;
        this.signatureMove = signatureMove;
    }

    public void flameThrower() {
        System.out.println(getName() + " spuwt een vuurstraal met intensiteit " + flameIntensity + "!");
    }

    public void fireLash() {
        System.out.println(getName() + " slaat met " + signatureMove + "!");
    }

    @Override
    public void speaks() {
        System.out.println(getName() + " brult: Char-char!");
    }

    @Override
    public void attack() {
        System.out.println(getName() + " valt aan met vuurintensiteit " + flameIntensity + " en " + signatureMove + "!");
    }

    @Override
    public void specialMove() {
        System.out.println(getName() + " activeert " + signatureMove + " met vlammekracht " + flameIntensity + "!");
    }

    public int getFlameIntensity() {
        return flameIntensity;
    }

    public void setFlameIntensity(int flameIntensity) {
        this.flameIntensity = flameIntensity;
    }

    public String getSignatureMove() {
        return signatureMove;
    }

    public void setSignatureMove(String signatureMove) {
        this.signatureMove = signatureMove;
    }
}