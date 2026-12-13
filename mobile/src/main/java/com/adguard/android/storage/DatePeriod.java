package com.adguard.android.storage;

public enum DatePeriod implements x5.e {
    Today(1),
    LastWeek(2),
    LastMonth(3),
    AllTime(4);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, DatePeriod.class, "values", "values()[Lcom/adguard/android/storage/DatePeriod;", 0);
            }

            public final DatePeriod[] b() { return DatePeriod.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    DatePeriod(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }
}
