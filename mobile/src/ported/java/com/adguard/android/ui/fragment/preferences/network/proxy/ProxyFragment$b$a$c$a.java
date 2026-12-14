package com.adguard.android.ui.fragment.preferences.network.proxy;

/** ProxyFragment.kt */
public final class ProxyFragment$b$a$c$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$b$a$c$a e;

    static {
        com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$b$a$c$a item = new com.adguard.android.ui.fragment.preferences.network.proxy.ProxyFragment$b$a$c$a();
        e = item;
    }

    public ProxyFragment$b$a$c$a() {
        super(2);
    }

    public final Boolean a(N4.S item, int value) {
        kotlin.jvm.internal.p.g((Object) item, "$this$hideIf");
        boolean flag = item instanceof o2.D0;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        o2.D0 item2 = (o2.D0) item;
        o2.y0 item3 = item2.b();
        o2.A0 item4 = item3.e();
        o2.K0 item5 = o2.K0.ProxyEnabled;
        o2.A0$d item6 = new o2.A0$d(item5);
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item4, (Object) item6);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object, Object object2) {
        N4.S item = (N4.S) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
