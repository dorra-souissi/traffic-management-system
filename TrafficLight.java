
public class TrafficLight {

    public enum State {
        RED, GREEN, YELLOW
    }

    private State lightA = State.RED;
    private State lightB = State.RED;
    private State lightC = State.RED;

    public synchronized void setGreen(String route) {

        resetLights();

        switch (route) {
            case "A":
                lightA = State.GREEN;
                break;

            case "B":
                lightB = State.GREEN;
                break;

            case "C":
                lightC = State.GREEN;
                break;
        }

        displayLights();
    }

    public synchronized void setYellow(String route) {

        resetLights();

        switch (route) {
            case "A":
                lightA = State.YELLOW;
                break;

            case "B":
                lightB = State.YELLOW;
                break;

            case "C":
                lightC = State.YELLOW;
                break;
        }

        displayLights();
    }

    public synchronized void setAllRed() {

        resetLights();
        displayLights();
    }

    private void resetLights() {

        lightA = State.RED;
        lightB = State.RED;
        lightC = State.RED;
    }

    private void displayLights() {

        System.out.println("\n----- TRAFFIC LIGHTS -----");
        System.out.println("Route A: " + lightA);
        System.out.println("Route B: " + lightB);
        System.out.println("Route C: " + lightC);
        System.out.println("--------------------------");
    }
}


