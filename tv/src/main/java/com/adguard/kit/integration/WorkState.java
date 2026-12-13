package com.adguard.kit.integration;

public enum WorkState implements t4.e {
    Undefined(0),
    NoWork(1),
    OnlyAdGuardWork(2),
    OnlyAdGuardVpnWork(3),
    CollectiveWork(4);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, WorkState.class, "values", "values()[Lcom/adguard/kit/integration/WorkState;", 0);
            }

            public final WorkState[] t() { return WorkState.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    WorkState(int code) {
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
