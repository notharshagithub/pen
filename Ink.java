public class Ink {

    private String colour;
    private int inkLevel;
    private static final int MAX_LEVEL = 100;

    public Ink(String colour, int inkLevel) {
        this.colour = colour;
        this.inkLevel = Math.min(inkLevel, MAX_LEVEL);
    }

    public void refill(int amount) {
        inkLevel = Math.min(inkLevel + amount, MAX_LEVEL);
        System.out.println("  [Ink] Refilled. Ink level is now: " + inkLevel + "%");
    }

    public boolean consume(int amount) {
        if (inkLevel < amount)
            return false;
        inkLevel -= amount;
        return true;
    }

    public boolean isEmpty() {
        return inkLevel == 0;
    }

    public int getLevel() {
        return inkLevel;
    }

    public String getColour() {
        return colour;
    }

    @Override
    public String toString() {
        return "Ink(colour=" + colour + ", level=" + inkLevel + "%)";
    }
}
