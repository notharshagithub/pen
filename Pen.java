public class Pen {

    private String brand;
    private String model;
    private Ink ink;
    private PenState state;

    private static final int INK_PER_WRITE = 5;

    public Pen(String brand, String model, Ink ink) {
        this.brand = brand;
        this.model = model;
        this.ink = ink;
        this.state = PenState.IDLE;
    }

    public void start() {
        if (state != PenState.IDLE) {
            System.out.println("  [Pen] Cannot start. Current state: " + state);
            return;
        }
        if (ink.isEmpty()) {
            System.out.println("  [Pen] Cannot start. Ink is empty!");
            return;
        }
        state = PenState.WRITING;
        System.out.println("  [Pen] Started. Ready to write. (Ink: " + ink.getLevel() + "%)");
    }

    public void write(String text) {
        if (state != PenState.WRITING) {
            System.out.println("  [Pen] Cannot write. Please call start() first. State: " + state);
            return;
        }
        if (!ink.consume(INK_PER_WRITE)) {
            System.out.println("  [Pen] Out of ink! Please refill.");
            state = PenState.IDLE;
            return;
        }
        System.out.println("  [Pen] Writing: \"" + text + "\"  (Ink left: " + ink.getLevel() + "%)");
    }

    public void close() {
        if (state != PenState.WRITING) {
            System.out.println("  [Pen] Cannot close. Pen is not open. State: " + state);
            return;
        }
        state = PenState.CLOSED;
        System.out.println("  [Pen] Pen closed/capped.");
    }

    public void refill(int amount) {
        ink.refill(amount);
        state = PenState.IDLE;
        System.out.println("  [Pen] Pen reset to IDLE after refill.");
    }

    public int getInkLevel() {
        return ink.getLevel();
    }

    public PenState getState() {
        return state;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    @Override
    public String toString() {
        return "Pen(" + brand + " " + model + ", state=" + state + ", " + ink + ")";
    }
}
