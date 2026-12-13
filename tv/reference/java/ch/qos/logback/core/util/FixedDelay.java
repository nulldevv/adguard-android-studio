package ch.qos.logback.core.util;

/* JADX INFO: loaded from: classes.dex */
public class FixedDelay implements DelayStrategy {
    private long nextDelay;
    private final long subsequentDelay;

    /* JADX WARN: Illegal instructions before constructor call */
    public FixedDelay(int i9) {
        long j9 = i9;
        this(j9, j9);
    }

    @Override // ch.qos.logback.core.util.DelayStrategy
    public long nextDelay() {
        long j9 = this.nextDelay;
        this.nextDelay = this.subsequentDelay;
        return j9;
    }

    public FixedDelay(long j9, long j10) {
        this.nextDelay = j9;
        this.subsequentDelay = j10;
    }
}
