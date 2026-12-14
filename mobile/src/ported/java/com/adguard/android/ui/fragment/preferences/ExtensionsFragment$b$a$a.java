package com.adguard.android.ui.fragment.preferences;

/** ExtensionsFragment.kt */
public final class ExtensionsFragment$b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d i;

    public ExtensionsFragment$b$a$a(kotlin.jvm.functions.Function1 function1, com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item) {
        super(1);
        this.e = function1;
        this.i = item;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d item = this.i;
        function1.invoke((Object) item);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
