package W7;

/** DurationUnitJvm.kt */
public class f {
    public f() {}

    public static final double a(double value, W7.e sourceUnit, W7.e targetUnit) {
        kotlin.jvm.internal.p.f((Object) sourceUnit, "sourceUnit");
        kotlin.jvm.internal.p.f((Object) targetUnit, "targetUnit");
        java.util.concurrent.TimeUnit timeUnit = targetUnit.getTimeUnit$kotlin_stdlib();
        java.util.concurrent.TimeUnit timeUnit2 = sourceUnit.getTimeUnit$kotlin_stdlib();
        long value2 = timeUnit.convert(1L, timeUnit2);
        int value3 = Long.compare(value2, 0L);
        if (value3 <= 0) {
            java.util.concurrent.TimeUnit timeUnit3 = sourceUnit.getTimeUnit$kotlin_stdlib();
            java.util.concurrent.TimeUnit timeUnit4 = targetUnit.getTimeUnit$kotlin_stdlib();
            long value4 = timeUnit3.convert(1L, timeUnit4);
            double value5 = (double) value4;
            return (value / value5);
        }
        double value6 = (double) value2;
        return (value * value6);
    }

    public static final long b(long value, W7.e sourceUnit, W7.e targetUnit) {
        kotlin.jvm.internal.p.f((Object) sourceUnit, "sourceUnit");
        kotlin.jvm.internal.p.f((Object) targetUnit, "targetUnit");
        java.util.concurrent.TimeUnit timeUnit = targetUnit.getTimeUnit$kotlin_stdlib();
        java.util.concurrent.TimeUnit timeUnit2 = sourceUnit.getTimeUnit$kotlin_stdlib();
        return timeUnit.convert(value, timeUnit2);
    }

    public static final long c(long value, W7.e sourceUnit, W7.e targetUnit) {
        kotlin.jvm.internal.p.f((Object) sourceUnit, "sourceUnit");
        kotlin.jvm.internal.p.f((Object) targetUnit, "targetUnit");
        java.util.concurrent.TimeUnit timeUnit = targetUnit.getTimeUnit$kotlin_stdlib();
        java.util.concurrent.TimeUnit timeUnit2 = sourceUnit.getTimeUnit$kotlin_stdlib();
        return timeUnit.convert(value, timeUnit2);
    }
}
