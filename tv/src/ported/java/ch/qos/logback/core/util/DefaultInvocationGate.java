package ch.qos.logback.core.util;

public class DefaultInvocationGate implements ch.qos.logback.core.util.InvocationGate {
    static final int DEFAULT_MASK = 15;
    static final int MASK_DECREASE_RIGHT_SHIFT_COUNT = 2;
    private static final long MASK_DECREASE_THRESHOLD = 800L;
    private static final long MASK_INCREASE_THRESHOLD = 100L;
    private static final int MAX_MASK = 65535;
    private long invocationCounter;
    long lowerLimitForMaskMatch;
    private volatile long mask;
    private long maxDelayThreshold;
    private long minDelayThreshold;
    long upperLimitForNoMaskMatch;

    public DefaultInvocationGate() {
        this(100L, 800L, System.currentTimeMillis());
    }

    public DefaultInvocationGate(long value, long value2, long value3) {
        this.mask = 15L;
        this.invocationCounter = 0L;
        this.minDelayThreshold = value;
        this.maxDelayThreshold = value2;
        long value4 = (value + value3);
        this.lowerLimitForMaskMatch = value4;
        long value5 = (value3 + value2);
        this.upperLimitForNoMaskMatch = value5;
    }

    private void decreaseMask() {
        long value = this.mask;
        long value2 = (value >>> 2);
        this.mask = value2;
    }

    private void increaseMask() {
        long value = this.mask;
        int value2 = Long.compare(value, 65535L);
        if (value2 < 0) {
            long value3 = this.mask;
            long value4 = (value3 << 1);
            long value5 = (value4 | 1L);
            this.mask = value5;
            return;
        }
    }

    private void updateLimits(long value) {
        long value2 = this.minDelayThreshold;
        long value3 = (value2 + value);
        this.lowerLimitForMaskMatch = value3;
        long value4 = this.maxDelayThreshold;
        long value5 = (value + value4);
        this.upperLimitForNoMaskMatch = value5;
    }

    public long getInvocationCounter() {
        return this.invocationCounter;
    }

    public long getMask() {
        return this.mask;
    }

    public final boolean isTooSoon(long value) {
        long value2 = this.invocationCounter;
        long value3 = (1L + value2);
        this.invocationCounter = value3;
        long value4 = this.mask;
        long value5 = (value2 & value4);
        long value6 = this.mask;
        int value7 = Long.compare(value5, value6);
        if (value7 != 0) {
            if (0 == 0) {
                long value8 = this.upperLimitForNoMaskMatch;
                int value9 = Long.compare(value, value8);
                if (value9 <= 0) {
                    int value10 = (0 ^ 1);
                    return (value10 != 0);
                }
                this.decreaseMask();
                this.updateLimits(value);
                return false;
            }
            long value11 = this.lowerLimitForMaskMatch;
            int value12 = Long.compare(value, value11);
            if (value12 >= 0) {
                this.updateLimits(value);
                int value13 = (0 ^ 1);
                return (value13 != 0);
            }
            this.increaseMask();
            this.updateLimits(value);
            int value14 = (0 ^ 1);
            return (value14 != 0);
        }
        if (1 == 0) {
            long value15 = this.upperLimitForNoMaskMatch;
            int value16 = Long.compare(value, value15);
            if (value16 <= 0) {
                int value17 = (1 ^ 1);
                return (value17 != 0);
            }
            this.decreaseMask();
            this.updateLimits(value);
            return false;
        }
        long value18 = this.lowerLimitForMaskMatch;
        int value19 = Long.compare(value, value18);
        if (value19 >= 0) {
            this.updateLimits(value);
            int value20 = (1 ^ 1);
            return (value20 != 0);
        }
        this.increaseMask();
        this.updateLimits(value);
        int value21 = (1 ^ 1);
        return (value21 != 0);
    }
}
