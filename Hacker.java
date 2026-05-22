public class Hacker extends Agent implements Hackable {

    public Hacker(String name, int hp) throws DeadAgentException {
        super(name, hp);
    }

    @Override
    public void ultimateSkill() {
        System.out.println(name + " menyebarkan Virus EMP!");
    }

    @Override
    public void bypassFirewall() {
        System.out.println("Firewall jebol dalam 3 detik.");
    }
}