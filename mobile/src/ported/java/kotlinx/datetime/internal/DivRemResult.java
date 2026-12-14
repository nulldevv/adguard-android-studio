package kotlinx.datetime.internal;

/** math.kt */
public final class DivRemResult {
    private final long q;
    private final long r;

    public DivRemResult(long value, long value2) {
        this.q = value;
        this.r = value2;
    }

    public final long component1() {
        return this.q;
    }

    public final long component2() {
        return this.r;
    }

    public final long getQ() {
        return this.q;
    }

    public final long getR() {
        return this.r;
    }
}
