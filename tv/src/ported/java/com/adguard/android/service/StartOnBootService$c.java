package com.adguard.android.service;
import m6.E;
import e4.b;
import e.j;
import e.d;
import J3.a;

/** StartOnBootService.kt */
public final class StartOnBootService$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final com.adguard.android.service.StartOnBootService$c e;

    static {
        com.adguard.android.service.StartOnBootService$c item = new com.adguard.android.service.StartOnBootService$c();
        e = item;
    }

    public StartOnBootService$c() {
        super(2);
    }

    public final void a(a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$null");
        kotlin.jvm.internal.p.f((Object) context, "context");
        b item2 = item.p();
        int value = j.t0;
        String text = context.getString(value);
        kotlin.jvm.internal.p.e((Object) text, "getString(...)");
        item2.g((CharSequence) text);
        int value2 = d.b;
        item.w(value2);
    }

    public Object invoke(Object object, Object object2) {
        a item = (a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        E item2 = E.a;
        return item2;
    }
}
