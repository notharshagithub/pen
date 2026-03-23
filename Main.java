public class Main {
    public static void main(String[] args) {

        System.out.println("=== Creating a new pen ===");
        Ink ink = new Ink("Blue", 30);
        Pen pen = new Pen("Reynolds", "045", ink);
        System.out.println(pen);

        System.out.println("\n=== Normal usage ===");
        pen.start();
        pen.write("Hello World");
        pen.write("This is Java");
        pen.close();
        System.out.println("State after close: " + pen.getState());

        System.out.println("\n=== Re-open and write more ===");
        pen.start();
        System.out.println("  (Pen is CLOSED — must go back to IDLE via refill or new pen)");

        System.out.println("\n=== Refill resets to IDLE ===");
        pen.refill(50);
        pen.start();
        pen.write("After refill");
        pen.close();

        System.out.println("\n=== Error scenarios ===");
        pen.write("Forgot to start");
        pen.start();

        System.out.println("\n=== Ink runs out ===");
        Pen pen2 = new Pen("Cello", "Gripper", new Ink("Black", 10));
        pen2.start();
        pen2.write("Line 1");
        pen2.write("Line 2");
        pen2.write("Line 3");
        System.out.println("State: " + pen2.getState() + ", Ink: " + pen2.getInkLevel() + "%");

        System.out.println("\n=== Cannot start empty pen ===");
        pen2.start();
    }
}
