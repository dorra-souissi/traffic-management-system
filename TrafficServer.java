
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.CountDownLatch;

public class TrafficServer {

    private static final int PORT = 5000;

    private final TrafficController controller;

    private final Set<String> receivedRoutes = new HashSet<>();

    private final CountDownLatch latch = new CountDownLatch(3);

    public TrafficServer() {
        TrafficLight trafficLight = new TrafficLight();
        controller = new TrafficController(trafficLight);
    }

    public void startServer() {

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Serveur demarre !");
            System.out.println("En attente des 3 routes...\n");

            for (int i = 0; i < 3; i++) {

                Socket socket = serverSocket.accept();

                Thread clientThread = new Thread(() -> {
                    handleClient(socket);
                });

                clientThread.start();
            }

            latch.await();

            System.out.println("\nLes 3 routes sont configurees.");

            controller.start();

        } catch (Exception e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
    }

    private void handleClient(Socket socket) {

        try (
            Socket client = socket;
            BufferedReader input = new BufferedReader(
                    new InputStreamReader(client.getInputStream())
            )
        ) {

            String message = input.readLine();

            if (message != null) {

                TrafficSensor sensor =
                        TrafficSensor.fromMessage(message);

                synchronized (receivedRoutes) {

                    if (receivedRoutes.contains(sensor.getRoute())) {
                        System.out.println(
                                "Route " + sensor.getRoute()
                                + " deja enregistree."
                        );
                        return;
                    }

                    receivedRoutes.add(sensor.getRoute());

                    controller.updateVehicleCount(
                            sensor.getRoute(),
                            sensor.getVehicleCount()
                    );

                    System.out.println(
                            "Route " + sensor.getRoute()
                            + " : " + sensor.getVehicleCount()
                            + " voitures enregistrees."
                    );

                    latch.countDown();
                }
            }

        } catch (Exception e) {
            System.out.println("Erreur client : " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        TrafficServer server = new TrafficServer();

        server.startServer();
    }
}



