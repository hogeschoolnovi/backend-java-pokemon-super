public abstract class Pokemon {
    private String name;
    private int hp;

    public Pokemon(String name, int hp) {
        this.name = name;
        this.hp = hp;
    }

    public void eats() {
        System.out.println(name + " eet een Poké-snack.");
    }

    public void speaks() {
        System.out.println(name + " maakt een geluid.");
    }

    public abstract void attack();

    public abstract void specialMove();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
}