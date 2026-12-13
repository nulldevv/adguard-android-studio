package com.adguard.android.storage;

public enum Theme implements x5.e {
    System(0),
    Light(1),
    Dark(2),
    SystemDynamic(3);

    private final int code;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends x5.e$a {
        public static final class a extends kotlin.jvm.internal.n implements t7.a {
            public static final a e = new a();

            public a() {
                super(0, Theme.class, "values", "values()[Lcom/adguard/android/storage/Theme;", 0);
            }

            public final Theme[] b() { return Theme.values(); }

            @Override
            public Object invoke() { return b(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    Theme(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return $ENTRIES;
    }

    @Override
    public int getCode() {
        return this.code;
    }

    public String getName() {
        return name();
    }
}
