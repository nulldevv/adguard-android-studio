package L5;

/** TimeCalculator.kt */
public final class k {
    public static final L5.k a;

    static {
        L5.k item = new L5.k();
        a = item;
    }

    public k() {}

    public final long a(long value, int value2) {
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.setTimeInMillis(value);
        calendar.add(5, value2);
        return calendar.getTimeInMillis();
    }

    public final Integer b(java.util.Date date) {
        L5.g item = L5.g.a;
        long value = System.currentTimeMillis();
        long value2 = item.a(value);
        if (date == null) {
            return null;
        }
        long value3 = date.getTime();
        long value4 = item.a(value3);
        long value5 = (value4 - value2);
        double value6 = (double) value5;
        double value7 = (value6 / 86400000.0d);
        int value8 = v7.a.c(value7);
        return Integer.valueOf(value8);
    }
}
