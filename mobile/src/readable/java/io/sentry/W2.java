package io.sentry;

import io.sentry.util.p;
import io.sentry.util.u;

/** TracesSampler.java */
public final class W2 {
    public static final Double c = 1.0;
    public final q2 a;
    public final io.sentry.util.s b;

    public W2(q2 value) {
        this((q2)p.c(value, "options are required"), null);
    }

    public W2(q2 value, io.sentry.util.s value2) {
        this.a = value;
        this.b = value2;
    }

    public final io.sentry.util.s a() {
        io.sentry.util.s value = this.b;
        io.sentry.util.s value2 = value;
        if (value == null) {
            value2 = u.a();
        }

        return value2;
    }

    public X2 b(d1 value) {
        X2 value2 = value.a().g();
        if (value2 != null) {
            return value2;
        } else {
            this.a.getProfilesSampler();
            Double profilesSampleRate = this.a.getProfilesSampleRate();
            boolean flag = profilesSampleRate != null && this.c(profilesSampleRate);

            this.a.getTracesSampler();
            X2 value3 = value.a().u();
            if (value3 != null) {
                return value3;
            } else {
                Double tracesSampleRate = this.a.getTracesSampleRate();
                Boolean enableTracing = this.a.getEnableTracing();
                Double value4;
                if (Boolean.TRUE.equals(enableTracing)) {
                    value4 = c;
                } else {
                    value4 = null;
                }

                Double value5 = tracesSampleRate;
                if (tracesSampleRate == null) {
                    value5 = value4;
                }

                double amount = Math.pow(2.0, this.a.getBackpressureMonitor().a());
                Double value6;
                if (value5 == null) {
                    value6 = null;
                } else {
                    value6 = value5 / amount;
                }

                if (value6 != null) {
                    return new X2(this.c(value6), value6, flag, profilesSampleRate);
                } else {
                    Boolean value7 = Boolean.FALSE;
                    return new X2(value7, null, value7, null);
                }
            }
        }
    }

    public final boolean c(Double value) {
        boolean flag = !(value < this.a().c());

        return flag;
    }
}
