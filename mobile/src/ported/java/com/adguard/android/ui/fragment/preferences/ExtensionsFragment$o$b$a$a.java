package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$o$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a e;

    static {
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a item = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a();
        e = item;
    }

    public ExtensionsFragment$o$b$a$a() {
        super(1);
    }

    public final Boolean a(N4.S item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$swipeIf");
        boolean flag = item instanceof o2.D0;
        if (!flag) {
            return Boolean.valueOf(false);
        }
        o2.D0 item2 = (o2.D0) item;
        o2.y0 item3 = item2.b();
        o2.A0 item4 = item3.e();
        boolean flag2 = item4 instanceof o2.A0$a;
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        N4.S item = (N4.S) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
