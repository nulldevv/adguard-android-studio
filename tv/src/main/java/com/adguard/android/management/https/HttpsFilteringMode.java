package com.adguard.android.management.https;

public enum HttpsFilteringMode implements t4.e {
    AllExceptDomainsFromList(0),
    OnlyDomainsFromList(1);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, HttpsFilteringMode.class, "values", "values()[Lcom/adguard/android/management/https/HttpsFilteringMode;", 0);
            }

            public final HttpsFilteringMode[] t() { return HttpsFilteringMode.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    HttpsFilteringMode(int code) {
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
