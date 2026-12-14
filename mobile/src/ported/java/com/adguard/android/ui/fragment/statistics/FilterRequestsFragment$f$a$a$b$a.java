package com.adguard.android.ui.fragment.statistics;

/** FilterRequestsFragment.kt */
public final class FilterRequestsFragment$f$a$a$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$a e;

    static {
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$a item = new com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$b$a();
        e = item;
    }

    public FilterRequestsFragment$f$a$a$b$a() {
        super(2);
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c item2 = (com.adguard.android.ui.fragment.statistics.FilterRequestsFragment$f$a$a$c) item;
        h.d$d item3 = item2.i();
        String text = item3.a();
        boolean flag2 = N8.o.N((CharSequence) text, (CharSequence) query, true);
        if (flag2) {
            return Boolean.valueOf(true);
        }
        h.d$d item4 = item2.i();
        String text2 = item4.b();
        boolean flag3 = N8.o.N((CharSequence) text2, (CharSequence) query, true);
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
