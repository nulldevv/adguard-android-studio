package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$A extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public DnsServersListFragment$A(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        L2.f$e item2 = (L2.f$e) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.e();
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
