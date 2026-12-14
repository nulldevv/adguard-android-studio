package com.adguard.android.ui.fragment.protection.dns;

/** AutomaticDnsFragment.kt */
public final class AutomaticDnsFragment$k extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public AutomaticDnsFragment$k(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        L2.a$d item2 = (L2.a$d) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.h();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
