package hitCounter.models;


public class Main {
    public static void main(String[] args) throws InterruptedException {
        hitCounter.models.HitCounterDAO dao = new HitCounterDAO(8);

        CounterStrategy strategy = new SlidingWindowStrategy(300);
        HitCounterService service = new HitCounterService(dao, strategy);
        System.out.println("Starting hit simulation...");
        for (int i = 0; i < 1000; i++) {
            service.logHit();
        }

        System.out.println("Total hits in last 5 minutes: " + service.getHitsInWindow());

        System.out.println("Waiting 2 seconds...");
        Thread.sleep(2000);
        for (int i = 0; i < 500; i++) {
            service.logHit();
        }

        System.out.println("Updated stats: " + service.getHitsInWindow());
    }
}