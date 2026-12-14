package io.sentry.android.core;

/** AndroidProfiler.java */
public class B$a implements io.sentry.android.core.internal.util.t$b {
    public float a;
    public final io.sentry.android.core.B b;

    public B$a(io.sentry.android.core.B item) {
        this.b = item;
        this.a = 0.0f;
    }

    public void d(long value, long value2, long value3, long value4, boolean flag, boolean flag2, float value5) {
        long value6 = System.nanoTime();
        long value7 = (value2 - value6);
        long value8 = android.os.SystemClock.elapsedRealtimeNanos();
        long value9 = (value7 + value8);
        io.sentry.android.core.B item = this.b;
        long value10 = io.sentry.android.core.B.b(item);
        long value11 = (value9 - value10);
        int value12 = Long.compare(value11, 0L);
        if (value12 >= 0) {
            if (!flag2) {
                if (!flag) {
                    float value13 = this.a;
                    int value14 = (value5 == value13 ? 0 : value5 > value13 ? 1 : -1);
                    if (value14 == 0) {
                        return;
                    }
                    this.a = value5;
                    io.sentry.android.core.B item2 = this.b;
                    java.util.ArrayDeque arrayDeque = io.sentry.android.core.B.e(item2);
                    Long item3 = Long.valueOf(value11);
                    Float item4 = Float.valueOf(value5);
                    io.sentry.profilemeasurements.b item5 = new io.sentry.profilemeasurements.b(item3, (Number) item4);
                    arrayDeque.addLast((Object) item5);
                    return;
                }
                io.sentry.android.core.B item6 = this.b;
                java.util.ArrayDeque arrayDeque2 = io.sentry.android.core.B.d(item6);
                Long item7 = Long.valueOf(value11);
                Long item8 = Long.valueOf(value3);
                io.sentry.profilemeasurements.b item9 = new io.sentry.profilemeasurements.b(item7, (Number) item8);
                arrayDeque2.addLast((Object) item9);
                float value15 = this.a;
                int value16 = (value5 == value15 ? 0 : value5 > value15 ? 1 : -1);
                if (value16 == 0) {
                    return;
                }
                this.a = value5;
                io.sentry.android.core.B item10 = this.b;
                java.util.ArrayDeque arrayDeque3 = io.sentry.android.core.B.e(item10);
                Long item11 = Long.valueOf(value11);
                Float item12 = Float.valueOf(value5);
                io.sentry.profilemeasurements.b item13 = new io.sentry.profilemeasurements.b(item11, (Number) item12);
                arrayDeque3.addLast((Object) item13);
                return;
            }
            io.sentry.android.core.B item14 = this.b;
            java.util.ArrayDeque arrayDeque4 = io.sentry.android.core.B.c(item14);
            Long item15 = Long.valueOf(value11);
            Long item16 = Long.valueOf(value3);
            io.sentry.profilemeasurements.b item17 = new io.sentry.profilemeasurements.b(item15, (Number) item16);
            arrayDeque4.addLast((Object) item17);
            float value17 = this.a;
            int value18 = (value5 == value17 ? 0 : value5 > value17 ? 1 : -1);
            if (value18 == 0) {
                return;
            }
            this.a = value5;
            io.sentry.android.core.B item18 = this.b;
            java.util.ArrayDeque arrayDeque5 = io.sentry.android.core.B.e(item18);
            Long item19 = Long.valueOf(value11);
            Float item20 = Float.valueOf(value5);
            io.sentry.profilemeasurements.b item21 = new io.sentry.profilemeasurements.b(item19, (Number) item20);
            arrayDeque5.addLast((Object) item21);
            return;
        }
    }
}
