package com.adguard.android.storage;

public enum UpdateChannel implements t4.e {
    Release(0, "release"),
    Beta(1, "beta"),
    Nightly(2, "nightly");

    private final String channelName;
    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, UpdateChannel.class, "values", "values()[Lcom/adguard/android/storage/UpdateChannel;", 0);
            }

            public final UpdateChannel[] t() { return UpdateChannel.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    UpdateChannel(int code, String channelName) {
        this.code = code;
        this.channelName = channelName;
    }

    public static u6.a getEntries() {
        return $ENTRIES;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    @Override
    public int getCode() {
        return this.code;
    }
}
