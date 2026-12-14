package com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** SceneDialogActivity.kt */
public final class SceneDialogActivity$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$a e;

    static {
        com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$a item = new com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$a();
        e = item;
    }

    public SceneDialogActivity$a() {
        super(1);
    }

    public final m6.g a(androidx.activity.ComponentActivity componentActivity) {
        kotlin.jvm.internal.p.f((Object) componentActivity, "$this$null");
        y2.c item = new y2.c((String) null);
        Class type = I3.k.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        y2.a item2 = new y2.a(componentActivity);
        y2.b item3 = new y2.b((B6.a) null, componentActivity);
        androidx.lifecycle.ViewModelLazy viewModelLazy = new androidx.lifecycle.ViewModelLazy(kClass, (B6.a) item2, (B6.a) item, (B6.a) item3);
        return viewModelLazy;
    }

    public Object invoke(Object object) {
        androidx.activity.ComponentActivity componentActivity = (androidx.activity.ComponentActivity) object;
        m6.g item = this.a(componentActivity);
        return item;
    }
}
