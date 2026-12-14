package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$f$g extends kotlin.jvm.internal.n implements kotlin.jvm.functions.Function2 {
    public AllowListFragment$f$g(Object object) {
        super(2, object, I2.g.class, "setExclusionState", "setExclusionState(Ljava/lang/String;Z)V", 0);
    }

    public final void b(String p0, boolean flag) {
        kotlin.jvm.internal.p.g((Object) p0, "p0");
        Object object = this.receiver;
        I2.g item = (I2.g) object;
        item.w(p0, flag);
    }

    public Object invoke(Object object, Object object2) {
        String text = (String) object;
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        this.b(text, flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
