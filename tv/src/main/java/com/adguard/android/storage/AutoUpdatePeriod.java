package com.adguard.android.storage;

public enum AutoUpdatePeriod implements t4.e {
    Hour(0, 1),
    ThreeHours(1, 3),
    SixHours(2, 6),
    TwelveHours(3, 12),
    Day(4, 24),
    TwoDays(5, 48);

    private final int code;
    private final int hours;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, AutoUpdatePeriod.class, "values", "values()[Lcom/adguard/android/storage/AutoUpdatePeriod;", 0);
            }

            public final AutoUpdatePeriod[] t() { return AutoUpdatePeriod.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    AutoUpdatePeriod(int code, int hours) {
        this.code = code;
        this.hours = hours;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }

    public final int getHours() {
        return this.hours;
    }
}
