public class TrafficSensor {

    private String route;
    private int vehicleCount;

    public TrafficSensor(String route, int vehicleCount) {
        if (!route.equals("A") && !route.equals("B") && !route.equals("C")) {
            throw new IllegalArgumentException("Route invalide");
        }

        if (vehicleCount < 0) {
            throw new IllegalArgumentException("Nombre invalide");
        }

        this.route = route;
        this.vehicleCount = vehicleCount;
    }

    public String getRoute() {
        return route;
    }

    public int getVehicleCount() {
        return vehicleCount;
    }

    public String toMessage() {
        return route + "," + vehicleCount;
    }

    public static TrafficSensor fromMessage(String message) {
        String[] parts = message.split(",");

        if (parts.length != 2) {
            throw new IllegalArgumentException("Message invalide");
        }

        String route = parts[0].trim();
        int count = Integer.parseInt(parts[1].trim());

        return new TrafficSensor(route, count);
    }
}
