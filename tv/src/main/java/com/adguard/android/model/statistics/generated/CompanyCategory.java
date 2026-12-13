package com.adguard.android.model.statistics.generated;

public enum CompanyCategory implements t4.e {
    AUDIO_VIDEO_PLAYER(0),
    COMMENTS(1),
    CUSTOMER_INTERACTION(2),
    PORNVERTISING(3),
    ADVERTISING(4),
    ESSENTIAL(5),
    SITE_ANALYTICS(6),
    SOCIAL_MEDIA(7),
    MISC(8),
    CDN(9),
    HOSTING(10),
    UNKNOWN(11),
    EXTENSIONS(12),
    EMAIL(13),
    CONSENT(14),
    TELEMETRY(15),
    MOBILE_ANALYTICS(101),
    OTHER(-1);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, CompanyCategory.class, "values", "values()[Lcom/adguard/android/model/statistics/generated/CompanyCategory;", 0);
            }

            public final CompanyCategory[] t() { return CompanyCategory.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    CompanyCategory(int code) {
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
