package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$n$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function1 e;

    public ApplySettingsFragment$n$a$a(kotlin.jvm.functions.Function1 function1) {
        super(2);
        this.e = function1;
    }

    public final void a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, Enum item) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item, "item");
        kotlin.jvm.functions.Function1 function1 = this.e;
        Object object = function1.invoke((Object) item);
        String text = (String) object;
        view.setMiddleTitle(text);
        kotlin.jvm.functions.Function1 function12 = this.e;
        Object object2 = function12.invoke((Object) item);
        String text2 = (String) object2;
        view.setCompoundButtonTalkback(text2);
    }

    public Object invoke(Object object, Object object2) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object;
        Enum item = (Enum) object2;
        this.a(constructRTI, item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
