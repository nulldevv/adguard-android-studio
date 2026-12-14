package com.adguard.android.ui.fragment.protection.adblocking;

/** AllowListFragment.kt */
public final class AllowListFragment$f$f extends kotlin.jvm.internal.n implements t7.o {
    public AllowListFragment$f$f(Object object) {
        super(3, object, I2.g.class, "restoreExclusion", "restoreExclusion(ILjava/lang/String;Z)V", 0);
    }

    public final void b(int value, String p1, boolean flag) {
        kotlin.jvm.internal.p.g((Object) p1, "p1");
        Object object = this.receiver;
        I2.g item = (I2.g) object;
        item.u(value, p1, flag);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        Number number = (Number) object;
        int value = number.intValue();
        String text = (String) object2;
        Boolean item = (Boolean) object3;
        boolean flag = item.booleanValue();
        this.b(value, text, flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
