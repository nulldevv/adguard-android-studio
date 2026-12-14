package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$f$d extends kotlin.jvm.internal.r implements t7.o {
    public final com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment e;

    public AllowListFragment$f$d(com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment) {
        super(3);
        this.e = allowListFragment;
    }

    public final void a(String exclusion, boolean flag, kotlin.jvm.functions.Function1 editRuleInRecycler) {
        kotlin.jvm.internal.p.g((Object) exclusion, "exclusion");
        kotlin.jvm.internal.p.g((Object) editRuleInRecycler, "editRuleInRecycler");
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment allowListFragment = this.e;
        com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment.L(allowListFragment, exclusion, flag, editRuleInRecycler);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        String text = (String) object;
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        kotlin.jvm.functions.Function1 function1 = (kotlin.jvm.functions.Function1) object3;
        this.a(text, flag, function1);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
