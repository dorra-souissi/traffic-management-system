import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class TrafficController {

    private final TrafficLight trafficLight;

    private final Map<String, Integer> vehicleCounts =
            new ConcurrentHashMap<>();

    private final String[] routes = {"A", "B", "C"};

    private final int VEHICLE_TIME = 3;
    private final int MAX_GREEN = 20;
    private final int YELLOW_TIME = 3;
    private final int ALL_RED_TIME = 2;

    public TrafficController(TrafficLight trafficLight) {
        this.trafficLight = trafficLight;

        vehicleCounts.put("A", 0);
        vehicleCounts.put("B", 0);
        vehicleCounts.put("C", 0);
    }

    public void updateVehicleCount(String route, int count) {
        vehicleCounts.put(route, count);
    }

    private int getVehicleCount(String route) {
        return vehicleCounts.get(route);
    }

    private int getTotalVehicles() {
        return vehicleCounts.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    public void start() {

        System.out.println("\nSimulation commencee !");

        while (getTotalVehicles() > 0) {

            for (String route : routes) {

                if (getVehicleCount(route) > 0) {
                    manageRoute(route);
                }

                if (getTotalVehicles() == 0) {
                    break;
                }
            }
        }

        trafficLight.setAllRed();

        System.out.println("\nToutes les voitures sont passees !");
        System.out.println("Fin de la simulation.");
    }

    private void manageRoute(String route) {

        trafficLight.setGreen(route);

        int vehiclesPassed = 0;
        int maxVehicles = MAX_GREEN / VEHICLE_TIME;

        while (getVehicleCount(route) > 0
                && vehiclesPassed < maxVehicles) {

            waitSeconds(VEHICLE_TIME);

            int remaining = getVehicleCount(route) - 1;
            vehicleCounts.put(route, remaining);

            vehiclesPassed++;

            System.out.println(
                    "Route " + route
                    + " : voiture passee !"
                    + " Voitures restantes : " + remaining
            );
        }

        if (getTotalVehicles() > 0) {

            System.out.println("Route " + route + " : YELLOW");
            trafficLight.setYellow(route);
            waitSeconds(YELLOW_TIME);

            System.out.println("ALL RED");
            trafficLight.setAllRed();
            waitSeconds(ALL_RED_TIME);
        }
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
