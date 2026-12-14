package com.adguard.android.ui.fragment.protection.dns;

/** DnsModuleFragment.kt */
public final class DnsModuleFragment$f extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public DnsModuleFragment$f(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        L2.d$b item2 = (L2.d$b) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.f();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        C5.b item3 = this.e;
        Object object2 = item3.a();
        L2.d$b item4 = (L2.d$b) object2;
        if (item4 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag2 = item4.c();
        if (flag2 != true) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
