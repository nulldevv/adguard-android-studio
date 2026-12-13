package com.adguard.android.storage;

public enum DnsFallbackUpstreamsType implements t4.e {
    Automatic(0),
    None(1),
    CustomDns(2);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, DnsFallbackUpstreamsType.class, "values", "values()[Lcom/adguard/android/storage/DnsFallbackUpstreamsType;", 0);
            }

            public final DnsFallbackUpstreamsType[] t() { return DnsFallbackUpstreamsType.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    DnsFallbackUpstreamsType(int code) {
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
