package com.adguard.android.storage;

public enum DnsBootstrapUpstreamsType implements x5.e {
    Automatic(0),
    CustomDns(1);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, DnsBootstrapUpstreamsType.class, "values", "values()[Lcom/adguard/android/storage/DnsBootstrapUpstreamsType;", 0);
            }

            public final DnsBootstrapUpstreamsType[] b() { return DnsBootstrapUpstreamsType.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    DnsBootstrapUpstreamsType(int code) {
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
