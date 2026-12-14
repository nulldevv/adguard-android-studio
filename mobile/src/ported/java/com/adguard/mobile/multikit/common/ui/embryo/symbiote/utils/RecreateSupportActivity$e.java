package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity e;

    public RecreateSupportActivity$e(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity) {
        super(1);
        this.e = recreateSupportActivity;
    }

    public final void a(android.widget.ImageView it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        v3.d item = v3.d.a;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        m3.P item3 = item2.getBackground();
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity = this.e;
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a item4 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a(recreateSupportActivity, item2);
        item3.d((t7.a) item4);
    }

    public Object invoke(Object object) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        this.a(imageView);
        e7.E item = e7.E.a;
        return item;
    }
}
