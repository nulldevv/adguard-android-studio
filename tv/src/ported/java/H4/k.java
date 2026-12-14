package H4;

/** TimeCalculator.kt */
public final class k {
    public static final H4.k a;

    static {
        H4.k item = new H4.k();
        a = item;
    }

    public k() {}

    public final long a(long value, int value2) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.add(5, value2);
        return calendar.getTimeInMillis();
    }
}
