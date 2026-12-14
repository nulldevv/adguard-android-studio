package com.adguard.android.ui.view;

/** ConstructTTTS.kt */
public final class ConstructTTTS$a$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function2 e;

    public ConstructTTTS$a$f(kotlin.jvm.functions.Function2 function2) {
        super(1);
        this.e = function2;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function2 function2 = this.e;
        F2.g item = F2.g.Middle;
        Boolean item2 = Boolean.valueOf(flag);
        function2.invoke((Object) item, (Object) item2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
