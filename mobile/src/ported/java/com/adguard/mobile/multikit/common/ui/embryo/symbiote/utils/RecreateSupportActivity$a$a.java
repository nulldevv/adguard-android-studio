package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final m3.e e;
    public final m3.N i;
    public final android.app.Activity j;

    public RecreateSupportActivity$a$a(m3.e item, m3.N item2, android.app.Activity activity) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = activity;
    }

    public static void a(android.app.Activity activity) {
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a$a.b(activity);
    }

    public static final void b(android.app.Activity activity) {
        kotlin.jvm.internal.p.g((Object) activity, "$this_recreateWithRecreateSupportActivity");
        android.content.Intent intent = activity.getIntent();
        intent.putExtra("NEED_POST_KIT_RECREATE_PHASE3_KEY", true);
        activity.recreate();
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        m3.e item = this.e;
        m3.N item2 = this.i;
        m3.P item3 = item2.getBackground();
        Class type = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        m3.h.b(item, item3, 5000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (t7.a) null, 496, (Object) null);
        android.app.Activity activity = this.j;
        U4.a item4 = new U4.a(activity);
        activity.runOnUiThread((Runnable) item4);
    }
}
