public abstract class Agent {

    protected String name;
    private int hp;

    // Constructor
    public Agent(String name, int hp) throws DeadAgentException {
        this.name = name;
        setHp(hp);
    }

    // Getter
    public int getHp() {
        return hp;
    }

    // Setter dengan validasi
    public void setHp(int hp) throws DeadAgentException {

        if (hp <= 0) {
            throw new DeadAgentException("Agent mati! HP tidak boleh <= 0");
        }

        this.hp = hp;
    }

    // Method abstract
    public abstract void ultimateSkill();
}