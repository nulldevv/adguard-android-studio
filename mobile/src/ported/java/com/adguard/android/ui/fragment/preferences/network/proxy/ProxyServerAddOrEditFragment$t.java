package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyServerAddOrEditFragment.kt */
public final class ProxyServerAddOrEditFragment$t extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public ProxyServerAddOrEditFragment$t(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        S2.f$a item2 = (S2.f$a) object;
        if (item2 == null) {
            int value = (0 ^ 1);
            return Boolean.valueOf((value != 0));
        }
        boolean flag = item2.b();
        if (flag != true) {
            int value2 = (0 ^ 1);
            return Boolean.valueOf((value2 != 0));
        }
        int value3 = (1 ^ 1);
        return Boolean.valueOf((value3 != 0));
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
