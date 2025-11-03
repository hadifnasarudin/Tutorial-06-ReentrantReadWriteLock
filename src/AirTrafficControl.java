class Runway {
    private boolean isBusy = false;

    //    guna synchronized method, hanya satu flight guna runway
        public synchronized void useRunway(String flightName){
            try {

//                kalau runway tgh pakai tunggu
                while(isBusy) {
                    System.out.println(flightName + "is waiting for the runway...");
                    wait();
                }

//                runway digunakan oleh flight ni
                isBusy = true;
                System.out.println(flightName + " is requesting runway access...");
                Thread.sleep(1000); // simulate waiting

                System.out.println(flightName + " is taking off...");
                Thread.sleep(2000); // simulate takeoff time

                System.out.println(flightName + " has left the runway.\n");
                isBusy = false;

                notifyAll();

            } catch (InterruptedException e) {
                System.out.println( flightName + " was interrupted! Takeoff aborted due to heavy rain.\n");
            }
        }
    }

    class Airplane extends Thread{
        private String flightName;
        private Runway runway;

        public Airplane(String flightName, Runway runway){
            this.flightName = flightName;
            this.runway = runway;
        }

        @Override
        public void run(){
            runway.useRunway(flightName);
        }
    }

    public class AirTrafficControl{
        public static void main(String[] args) {
            Runway runway = new Runway();

            Thread flight1 = new Airplane("MAS01 EL-MARIACHI", runway);
            Thread flight2 = new Airplane("MAS02 EUDORA", runway);
            Thread flight3 = new Airplane("MAS03 DEJAVU", runway);
            Thread flight4 = new Airplane("MAS04 UTOPIA(VIP)", runway);


            //start semua flight
            flight1.start();
            flight2.start();
            flight3.start();
            flight4.start();

            try {
                // Control tower tunggu semua flight habis
                flight1.join();
                flight2.join();
                flight3.join();
                // Simulate interruption utk flight4
                System.out.println("⚠️ Control Tower: Heavy rain detected. Interrupting MAS04 UTOPIA flight!");
                flight4.interrupt();

                // Tunggu flight4 lepas interrupt
                flight4.join();
            } catch (InterruptedException e) {
                System.out.println("Control Tower was interrupted!");
            }

            System.out.println("All flights completed or interrupted. Control Tower closing operations.");
        }
    }
