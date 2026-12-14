package kotlinx.datetime;

/** DateTimePeriod.kt */
final class DateTimePeriodImpl extends kotlinx.datetime.DateTimePeriod {
    private final int days;
    private final int totalMonths;
    private final long totalNanoseconds;

    public DateTimePeriodImpl(int value, int value2, long value3) {
        super((kotlin.jvm.internal.h) null);
        this.totalMonths = value;
        this.days = value2;
        this.totalNanoseconds = value3;
    }

    public int getDays() {
        return this.days;
    }

    public int getTotalMonths$kotlinx_datetime() {
        return this.totalMonths;
    }

    public long getTotalNanoseconds$kotlinx_datetime() {
        return this.totalNanoseconds;
    }
}
