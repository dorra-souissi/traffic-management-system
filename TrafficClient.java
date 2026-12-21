import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class TrafficClient {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Choisir route (A, B ou C) : ");
        String route = scanner.nextLine().trim().toUpperCase();

        if (!route.equals("A") &&
            !route.equals("B") &&
            !route.equals("C")) {

            System.out.println("Route invalide.");
            return;
        }

        System.out.print("Nombre de voitures : ");

        int count;

        try {
            count = Integer.parseInt(scanner.nextLine());

            if (count < 0) {
                System.out.println("Nombre invalide.");
                return;
            }

        } catch (NumberFormatException e) {
            System.out.println("Entrez un nombre valide.");
            return;
        }

        try (
            Socket socket = new Socket("localhost", 5000);
            PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true
            )
        ) {

            TrafficSensor sensor = new TrafficSensor(route, count);

            output.println(sensor.toMessage());

            System.out.println("Donnees envoyees au serveur.");

        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}

