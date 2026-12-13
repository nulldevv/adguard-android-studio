package com.adguard.android.management.filtering;

public enum StealthModeLevel implements t4.e {
    Standard(0),
    High(1),
    Ultimate(2),
    Custom(3);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, StealthModeLevel.class, "values", "values()[Lcom/adguard/android/management/filtering/StealthModeLevel;", 0);
            }

            public final StealthModeLevel[] t() { return StealthModeLevel.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    StealthModeLevel(int code) {
        this.code = code;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }
}
