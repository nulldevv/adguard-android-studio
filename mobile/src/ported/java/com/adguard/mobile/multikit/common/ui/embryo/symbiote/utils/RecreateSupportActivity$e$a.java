package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$e$a extends kotlin.jvm.internal.r implements t7.a {
    public final com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity e;
    public final m3.N i;

    public RecreateSupportActivity$e$a(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity, m3.N item) {
        super(0);
        this.e = recreateSupportActivity;
        this.i = item;
    }

    public static void a(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity) {
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a.b(recreateSupportActivity);
    }

    public static final void b(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity) {
        kotlin.jvm.internal.p.g((Object) recreateSupportActivity, "this$0");
        ((android.app.Activity) recreateSupportActivity).finish();
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity = this.e;
        m3.e item = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity.a(recreateSupportActivity);
        m3.N item2 = this.i;
        m3.P item3 = item2.getBackground();
        Class type = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$d.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass;
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity2 = this.e;
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a$a item4 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a$a(recreateSupportActivity2);
        m3.h.b(item, item3, 5000L, array, (String) null, false, false, (kotlin.jvm.functions.Function1) null, (t7.a) item4, 240, (Object) null);
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity3 = this.e;
        U4.b item5 = new U4.b(recreateSupportActivity3);
        ((android.app.Activity) recreateSupportActivity3).runOnUiThread((Runnable) item5);
    }
}
