package com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** DialogActivity.kt */
public final class DialogActivity$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a e;

    static {
        com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a item = new com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a();
        e = item;
    }

    public DialogActivity$a() {
        super(1);
    }

    public final e7.g a(androidx.activity.ComponentActivity componentActivity) {
        kotlin.jvm.internal.p.g((Object) componentActivity, "$this$null");
        v3.c item = new v3.c((String) null);
        Class type = I4.g.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        v3.a item2 = new v3.a(componentActivity);
        v3.b item3 = new v3.b((t7.a) null, componentActivity);
        androidx.lifecycle.ViewModelLazy viewModelLazy = new androidx.lifecycle.ViewModelLazy(kClass, (t7.a) item2, (t7.a) item, (t7.a) item3);
        return viewModelLazy;
    }

    public Object invoke(Object object) {
        androidx.activity.ComponentActivity componentActivity = (androidx.activity.ComponentActivity) object;
        e7.g item = this.a(componentActivity);
        return item;
    }
}
