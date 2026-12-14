package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function2 e;

    public RegionalListsFragment$i$a$a(kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = function2;
    }

    public final Boolean a(N4.S item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$filterWithNormalizedQuery");
        kotlin.jvm.internal.p.g((Object) query, "query");
        boolean flag = item instanceof com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        kotlin.jvm.functions.Function2 function2 = this.e;
        Object object = function2.invoke((Object) item, (Object) query);
        Boolean item2 = (Boolean) object;
        boolean flag2 = item2.booleanValue();
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
