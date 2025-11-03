public class MasAirTrafficControl {

    // shared runway — only one airplane can use it at a time
    private final Object runway = new Object();

    //TASK 1: create airplane threads
    class Airplane extends Thread {

        Airplane(String name) {
            super(name); // set thread name
        }

        @Override
        public void run() {
            try {
                System.out.println(getName() + " is requesting runway access...");

                //TASK 3: synchronize access to runway
                synchronized (runway) {
                    System.out.println(getName() + " is taking off...");
                    Thread.sleep(2000); // simulate takeoff time
                    System.out.println(getName() + " has left the runway.");
                }

                System.out.println(getName() + " completed flight successfully.\n");

            } catch (InterruptedException e) {
                //TASK 5: handle interruption
                System.out.println(getName() + " was interrupted! Flight delayed due to bad weather.\n");
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {

        // create control tower (main object)
        MasAirTrafficControl controlTower = new MasAirTrafficControl();

        // TASK 1: create at least four airplane threads
        Airplane mas01 = controlTower.new Airplane("Flight MAS01 EL-MARIACHI");
        Airplane mas02 = controlTower.new Airplane("Flight MAS02 EUDORA");
        Airplane mas03 = controlTower.new Airplane("Flight MAS03 DEJAVU");
        Airplane mas04 = controlTower.new Airplane("Flight MAS04 UTOPIA");

        // TASK 2: set thread priorities
        mas01.setPriority(Thread.MAX_PRIORITY);  // VIP flight
        mas02.setPriority(Thread.NORM_PRIORITY); // Normal flight
        mas03.setPriority(Thread.MIN_PRIORITY);  // Low-priority flight
        mas04.setPriority(Thread.MAX_PRIORITY);  // Emergency flight

        System.out.println("=== MAS AIR TRAFFIC CONTROL SYSTEM START ===\n");

        // TASK 1: start flights
        mas01.start();
        mas02.start();
        mas03.start();
        mas04.start();

        // Wait for a short time before interruption
        Thread.sleep(1000);

        // TASK 5: interrupt one flight
        System.out.println("Control Tower: Flight MAS04 UTOPIA is delayed due to heavy rain.\n");
        mas04.interrupt();

        // TASK 4: wait for all flights to complete
        mas01.join();
        mas02.join();
        mas03.join();
        mas04.join();

        // TASK 4: final message
        System.out.println("All flights completed. Control Tower closing operations.");
    }
}
