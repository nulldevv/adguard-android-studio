package com.adguard.mobile.multikit.common.management.connectivity;

public enum NetworkType implements t4.e {
    None(0),
    WiFi(1),
    Cellular(2),
    Any(3);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, NetworkType.class, "values", "values()[Lcom/adguard/mobile/multikit/common/management/connectivity/NetworkType;", 0);
            }

            public final NetworkType[] t() { return NetworkType.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    NetworkType(int code) {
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
