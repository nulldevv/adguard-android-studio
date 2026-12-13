package com.adguard.android.ui.viewmodel.statistics.support;

public enum GroupedStatisticsSortedBy implements t4.e {
    MostBlocked(1),
    MostTracked(2),
    MostRequested(3);

    private final int code;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final Companion Companion = new Companion(null);

    // Preserve the compiled Kotlin companion contract for callers in the runtime.
    public static final class Companion extends t4.e$a {
        public static final class a extends kotlin.jvm.internal.n implements B6.a {
            public static final a e = new a();

            public a() {
                super(0, GroupedStatisticsSortedBy.class, "values", "values()[Lcom/adguard/android/ui/viewmodel/statistics/support/GroupedStatisticsSortedBy;", 0);
            }

            public final GroupedStatisticsSortedBy[] t() { return GroupedStatisticsSortedBy.values(); }

            @Override
            public Object invoke() { return t(); }
        }

        public Companion(kotlin.jvm.internal.h marker) { this(); }
        private Companion() { super(a.e); }
    }

    GroupedStatisticsSortedBy(int code) {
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
