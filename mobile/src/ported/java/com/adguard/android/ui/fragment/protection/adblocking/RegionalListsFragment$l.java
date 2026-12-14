package com.adguard.android.ui.fragment.protection.adblocking;

/** RegionalListsFragment.kt */
public final class RegionalListsFragment$l extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public RegionalListsFragment$l(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.X$a item2 = (I2.X$a) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.a();
        if (flag) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
