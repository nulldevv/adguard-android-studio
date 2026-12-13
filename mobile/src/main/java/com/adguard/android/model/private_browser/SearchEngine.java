package com.adguard.android.model.private_browser;

public enum SearchEngine implements x5.e {
    DuckDuckGo(0),
    Google(1),
    Bing(2),
    Yahoo(3),
    Baidu(4),
    Yandex(5);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, SearchEngine.class, "values", "values()[Lcom/adguard/android/model/private_browser/SearchEngine;", 0);
            }

            public final SearchEngine[] b() { return SearchEngine.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    SearchEngine(int code) {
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
