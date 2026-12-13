package ch.qos.logback.core.util;

/* JADX INFO: loaded from: classes.dex */
public class DefaultInvocationGate implements InvocationGate {
    static final int DEFAULT_MASK = 15;
    static final int MASK_DECREASE_RIGHT_SHIFT_COUNT = 2;
    private static final long MASK_DECREASE_THRESHOLD = 800;
    private static final long MASK_INCREASE_THRESHOLD = 100;
    private static final int MAX_MASK = 65535;
    private long invocationCounter;
    long lowerLimitForMaskMatch;
    private volatile long mask;
    private long maxDelayThreshold;
    private long minDelayThreshold;
    long upperLimitForNoMaskMatch;

    public DefaultInvocationGate() {
        this(MASK_INCREASE_THRESHOLD, MASK_DECREASE_THRESHOLD, System.currentTimeMillis());
    }

    private void decreaseMask() {
        this.mask >>>= 2;
    }

    private void increaseMask() {
        if (this.mask >= 65535) {
            return;
        }
        this.mask = (this.mask << 1) | 1;
    }

    private void updateLimits(long j9) {
        this.lowerLimitForMaskMatch = this.minDelayThreshold + j9;
        this.upperLimitForNoMaskMatch = j9 + this.maxDelayThreshold;
    }

    public long getInvocationCounter() {
        return this.invocationCounter;
    }

    public long getMask() {
        return this.mask;
    }

    @Override // ch.qos.logback.core.util.InvocationGate
    public final boolean isTooSoon(long j9) {
        long j10 = this.invocationCounter;
        this.invocationCounter = 1 + j10;
        boolean z9 = (j10 & this.mask) == this.mask;
        if (z9) {
            if (j9 < this.lowerLimitForMaskMatch) {
                increaseMask();
            }
            updateLimits(j9);
        } else if (j9 > this.upperLimitForNoMaskMatch) {
            decreaseMask();
            updateLimits(j9);
            return false;
        }
        return !z9;
    }

    public DefaultInvocationGate(long j9, long j10, long j11) {
        this.mask = 15L;
        this.invocationCounter = 0L;
        this.minDelayThreshold = j9;
        this.maxDelayThreshold = j10;
        this.lowerLimitForMaskMatch = j9 + j11;
        this.upperLimitForNoMaskMatch = j11 + j10;
    }
}
