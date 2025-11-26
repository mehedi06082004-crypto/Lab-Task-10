class TrafficLight {
    String color;
    int duration;

    TrafficLight(String color, int duration) {
        this.color = color;
        this.duration = duration;
    }

    void changeColor(String newColor) {
        color = newColor;
        System.out.println("Color changed to: " + color);
    }

    void checkSignal() {
        if (color.equalsIgnoreCase("Red")) {
            System.out.println("Stop!");
        } else if (color.equalsIgnoreCase("Green")) {
            System.out.println("Go!");
        } else {
            System.out.println("Caution!");
        }
    }
}

public class Main8 {
    public static void main(String[] args) {
        TrafficLight t = new TrafficLight("Red", 30);
        t.checkSignal();

        t.changeColor("Green");
        t.checkSignal();
    }
}
