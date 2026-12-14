package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity e;

    public RecreateSupportActivity$e(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity) {
        super(1);
        this.e = recreateSupportActivity;
    }

    public final void a(android.widget.ImageView it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        y2.d item = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.f((Object) kClass, (String) null);
        p2.M item2 = (p2.M) object;
        p2.O item3 = item2.getBackground();
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity = this.e;
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a item4 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e$a(recreateSupportActivity, item2);
        item3.a((B6.a) item4);
    }

    public Object invoke(Object object) {
        android.widget.ImageView imageView = (android.widget.ImageView) object;
        this.a(imageView);
        m6.E item = m6.E.a;
        return item;
    }
}
