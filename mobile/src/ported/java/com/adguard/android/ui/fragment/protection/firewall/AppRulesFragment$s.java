package com.adguard.android.ui.fragment.protection.firewall;

/** AppRulesFragment.kt */
public final class AppRulesFragment$s extends kotlin.jvm.internal.r implements t7.a {
    public final A7.f e;

    public AppRulesFragment$s(A7.f item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        A7.f item = this.e;
        t7.a item2 = (t7.a) item;
        Object object = item2.invoke();
        I2.B$f item3 = (I2.B$f) object;
        boolean flag = item3.i();
        if (!flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = item3.g();
        if (flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
