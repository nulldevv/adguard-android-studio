package com.adguard.android.ui.fragment.preferences;

/** ConfigureUpdatesFragment.kt */
public final class ConfigureUpdatesFragment$j extends kotlin.jvm.internal.r implements t7.a {
    public final C5.b e;

    public ConfigureUpdatesFragment$j(C5.b item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        C5.b item = this.e;
        Object object = item.a();
        I2.q$b item2 = (I2.q$b) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.d();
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
