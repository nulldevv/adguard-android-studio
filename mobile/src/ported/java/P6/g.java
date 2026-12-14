package P6;

/** Scheduler.java */
public abstract class g {
    public static boolean a;
    public static final long b;

    static {
        boolean flag = Boolean.getBoolean("rx3.scheduler.use-nanotime");
        a = flag;
        Long item = Long.getLong("rx3.scheduler.drift-tolerance", 15L);
        long value = item.longValue();
        String text = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        long value2 = P6.g.a(value, text);
        b = value2;
    }

    public g() {}

    public static long a(long value, String text) {
        boolean flag = "seconds".equalsIgnoreCase(text);
        if (!flag) {
            boolean flag2 = "milliseconds".equalsIgnoreCase(text);
            if (!flag2) {
                java.util.concurrent.TimeUnit timeUnit = java.util.concurrent.TimeUnit.MINUTES;
                return timeUnit.toNanos(value);
            }
            java.util.concurrent.TimeUnit timeUnit2 = java.util.concurrent.TimeUnit.MILLISECONDS;
            return timeUnit2.toNanos(value);
        }
        java.util.concurrent.TimeUnit timeUnit3 = java.util.concurrent.TimeUnit.SECONDS;
        return timeUnit3.toNanos(value);
    }

    public static long b(java.util.concurrent.TimeUnit timeUnit) {
        boolean flag = P6.g.a;
        if (flag) {
            long value = System.nanoTime();
            java.util.concurrent.TimeUnit timeUnit2 = java.util.concurrent.TimeUnit.NANOSECONDS;
            return timeUnit.convert(value, timeUnit2);
        }
        long value2 = System.currentTimeMillis();
        java.util.concurrent.TimeUnit timeUnit3 = java.util.concurrent.TimeUnit.MILLISECONDS;
        return timeUnit.convert(value2, timeUnit3);
    }

    public abstract P6.g$b c();

    public Q6.b d(Runnable runnable, long value, java.util.concurrent.TimeUnit timeUnit) {
        P6.g$b item = this.c();
        Runnable runnable2 = b7.a.l(runnable);
        P6.g$a item2 = new P6.g$a(runnable2, item);
        item.c((Runnable) item2, value, timeUnit);
        return item2;
    }
}
