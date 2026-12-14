package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$b$a extends kotlin.jvm.internal.r implements t7.o {
    public final String e;
    public final kotlin.jvm.functions.Function1 i;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d j;
    public final kotlin.jvm.functions.Function1 k;

    public ExtensionsFragment$b$a(String text, kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item, kotlin.jvm.functions.Function1 function12) {
        super(3);
        this.e = text;
        this.i = function1;
        this.j = item;
        this.k = function12;
    }

    public final void a(N4.e0$a item, com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI view, N4.P$b item2) {
        kotlin.jvm.internal.p.g((Object) item, "$this$null");
        kotlin.jvm.internal.p.g((Object) view, "view");
        kotlin.jvm.internal.p.g((Object) item2, "<anonymous parameter 1>");
        String text = this.e;
        view.setMiddleTitle(text);
        kotlin.jvm.functions.Function1 function1 = this.i;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item3 = this.j;
        Object object = function1.invoke((Object) item3);
        Boolean item4 = (Boolean) object;
        boolean flag = item4.booleanValue();
        kotlin.jvm.functions.Function1 function12 = this.k;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item5 = this.j;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b$a$a item6 = new com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b$a$a(function12, item5);
        view.v(flag, (kotlin.jvm.functions.Function1) item6);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        N4.e0$a item = (N4.e0$a) object;
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI constructRTI = (com.adguard.mobile.multikit.common.ui.view.construct.ConstructRTI) object2;
        N4.P$b item2 = (N4.P$b) object3;
        this.a(item, constructRTI, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
