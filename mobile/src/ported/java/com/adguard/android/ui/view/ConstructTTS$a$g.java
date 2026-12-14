package com.adguard.android.ui.view;

/** ConstructTTS.kt */
public final class ConstructTTS$a$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.view.ConstructTTS e;

    public ConstructTTS$a$g(com.adguard.android.ui.view.ConstructTTS constructTTS) {
        super(2);
        this.e = constructTTS;
    }

    public final void a(F2.f item, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "item");
        com.adguard.android.ui.view.ConstructTTS constructTTS = this.e;
        if (!flag) {
            com.adguard.android.ui.view.ConstructTTS.t(constructTTS, (F2.f) null);
            return;
        }
        com.adguard.android.ui.view.ConstructTTS.t(constructTTS, item);
    }

    public Object invoke(Object object, Object object2) {
        F2.f item = (F2.f) object;
        Boolean item2 = (Boolean) object2;
        boolean flag = item2.booleanValue();
        this.a(item, flag);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
