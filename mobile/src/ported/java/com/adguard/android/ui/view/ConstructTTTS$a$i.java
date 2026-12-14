package com.adguard.android.ui.view;

/** ConstructTTTS.kt */
public final class ConstructTTTS$a$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final com.adguard.android.ui.view.ConstructTTTS e;

    public ConstructTTTS$a$i(com.adguard.android.ui.view.ConstructTTTS constructTTTS) {
        super(2);
        this.e = constructTTTS;
    }

    public final void a(F2.g item, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "item");
        com.adguard.android.ui.view.ConstructTTTS constructTTTS = this.e;
        if (!flag) {
            com.adguard.android.ui.view.ConstructTTTS.u(constructTTTS, (F2.g) null);
            return;
        }
        com.adguard.android.ui.view.ConstructTTTS.u(constructTTTS, item);
    }

    public Object invoke(Object object, Object object2) {
        F2.g item = (F2.g) object;
        Boolean item2 = (Boolean) object2;
        boolean flag = item2.booleanValue();
        this.a(item, flag);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
