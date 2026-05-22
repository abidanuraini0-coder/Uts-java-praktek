public class GuildMain {

    public static void main(String[] args) {

        try {

            // Polymorphism (Upcasting)
            Agent[] agents = new Agent[2];

            agents[0] = new Hacker("Zero", 100);
            agents[1] = new Cyborg("Atlas", 120);

            // Loop ultimate skill
            for (Agent a : agents) {

                a.ultimateSkill();

                // instanceof + downcasting
                if (a instanceof Hackable) {

                    Hackable h = (Hackable) a;
                    h.bypassFirewall();
                }

                System.out.println();
            }

            // Uji coba exception
            System.out.println("=== Uji Setter HP ===");

            agents[0].setHp(-10);

        } catch (DeadAgentException e) {

            System.out.println("Custom Exception Tertangkap!");
            System.out.println(e.getMessage());
        }
    }
}