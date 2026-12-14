package com.adguard.android.ui.fragment;

/** HomeFragment.kt */
public final class b$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.internal.D e;
    public final kotlin.jvm.functions.Function2 i;

    public b$a(kotlin.jvm.internal.D item, kotlin.jvm.functions.Function2 function2) {
        super(0);
        this.e = item;
        this.i = function2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        kotlin.jvm.internal.D item = this.e;
        boolean flag = item.e;
        if (flag) {
            return;
        }
        kotlin.jvm.functions.Function2 function2 = this.i;
        z.e item2 = z.e.EnableNotificationsModal;
        z.e item3 = z.e.HomeScreen;
        function2.invoke((Object) item2, (Object) item3);
        kotlin.jvm.internal.D item4 = this.e;
        item4.e = true;
    }
}
