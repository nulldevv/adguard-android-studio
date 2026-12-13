package com.adguard.android.storage;

public enum FilterSecureDnsType implements x5.e {
    FilterOnTheFly(0),
    RedirectToDnsProxy(1);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, FilterSecureDnsType.class, "values", "values()[Lcom/adguard/android/storage/FilterSecureDnsType;", 0);
            }

            public final FilterSecureDnsType[] b() { return FilterSecureDnsType.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    FilterSecureDnsType(int code) {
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
