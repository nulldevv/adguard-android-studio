package com.adguard.mobile.multikit.common.management.filtering_log;

public enum FilteringLogEventStatus implements t4.e {
    Regular(0),
    Blocked(1),
    Allowed(2);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, FilteringLogEventStatus.class, "values", "values()[Lcom/adguard/mobile/multikit/common/management/filtering_log/FilteringLogEventStatus;", 0);
            }

            public final FilteringLogEventStatus[] t() { return FilteringLogEventStatus.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    FilteringLogEventStatus(int code) {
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
