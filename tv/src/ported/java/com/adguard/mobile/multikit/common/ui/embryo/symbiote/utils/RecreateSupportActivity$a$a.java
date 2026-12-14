package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$a$a extends kotlin.jvm.internal.r implements B6.a {
    public final p2.e e;
    public final p2.M i;
    public final android.app.Activity j;

    public RecreateSupportActivity$a$a(p2.e item, p2.M item2, android.app.Activity activity) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = activity;
    }

    public static void a(android.app.Activity activity) {
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a.b(activity);
    }

    public static final void b(android.app.Activity activity) {
        kotlin.jvm.internal.p.f((Object) activity, "$this_recreateWithRecreateSupportActivity");
        android.content.Intent intent = activity.getIntent();
        intent.putExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY", true);
        activity.recreate();
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        p2.e item = this.e;
        p2.M item2 = this.i;
        p2.O item3 = item2.getBackground();
        Class type = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        p2.g.b(item, item3, 5000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (B6.a) null, 496, (Object) null);
        android.app.Activity activity = this.j;
        R3.a item4 = new R3.a(activity);
        activity.runOnUiThread((Runnable) item4);
    }
}
