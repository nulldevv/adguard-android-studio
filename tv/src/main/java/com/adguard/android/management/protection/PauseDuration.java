package com.adguard.android.management.protection;

public enum PauseDuration implements t4.e {
    Seconds_30(0, 30000),
    Minutes_2(1, 120000),
    Minutes_5(2, 300000);

    private final int code;
    private final long millis;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, PauseDuration.class, "values", "values()[Lcom/adguard/android/management/protection/PauseDuration;", 0);
            }

            public final PauseDuration[] t() { return PauseDuration.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    PauseDuration(int code, long millis) {
        this.code = code;
        this.millis = millis;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }

    public final long getMillis() {
        return this.millis;
    }
}
