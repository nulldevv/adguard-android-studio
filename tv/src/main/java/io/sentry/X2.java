package io.sentry;

/** TracesSamplingDecision.java */
public final class X2 {
    public final Boolean a;
    public final Double b;
    public final Boolean c;
    public final Double d;

    public X2(Boolean value) {
        this(value, null);
    }

    public X2(Boolean value, Double value2) {
        this(value, value2, Boolean.FALSE, null);
    }

    public X2(Boolean value, Double value2, Boolean value3, Double value4) {
        this.a = value;
        this.b = value2;
        boolean flag = value && value3;

        this.c = flag;
        this.d = value4;
    }

    public Double a() {
        return this.d;
    }

    public Boolean b() {
        return this.c;
    }

    public Double c() {
        return this.b;
    }

    public Boolean d() {
        return this.a;
    }
}
