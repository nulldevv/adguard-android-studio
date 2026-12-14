package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$i$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$c e;

    static {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$c item = new com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$i$a$c();
        e = item;
    }

    public RegionalListsFragment$i$a$c() {
        super(2);
    }

    public final Boolean a(com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b item, String query) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) query, "query");
        String text = item.k();
        boolean flag = N8.o.N((CharSequence) text, (CharSequence) query, true);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b item = (com.adguard.android.ui.fragment.protection.adblocking.RegionalListsFragment$b) object;
        String text = (String) object2;
        Boolean item2 = this.a(item, text);
        return item2;
    }
}
