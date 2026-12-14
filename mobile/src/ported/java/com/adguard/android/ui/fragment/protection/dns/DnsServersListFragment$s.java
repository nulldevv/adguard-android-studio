package com.adguard.android.ui.fragment.protection.dns;

/** DnsServersListFragment.kt */
public final class DnsServersListFragment$s extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public DnsServersListFragment$s(C5.b item) {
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
        boolean flag = item2.i();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        C5.b item3 = this.e;
        Object object2 = item3.a();
        L2.f$e item4 = (L2.f$e) object2;
        if (item4 == null) {
            boolean flag2 = null instanceof L2.f$g$b;
            if (!flag2) {
                return Boolean.valueOf(false);
            }
            return Boolean.valueOf(true);
        }
        L2.f$g item5 = item4.k();
        boolean flag3 = item5 instanceof L2.f$g$b;
        if (!flag3) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
