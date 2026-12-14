package com.adguard.android.ui.fragment;

/** ApplySettingsFragment.kt */
public final class ApplySettingsFragment$n$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function1 e;

    public ApplySettingsFragment$n$a$b(kotlin.jvm.functions.Function1 function1) {
        super(2);
        this.e = function1;
    }

    public final void a(Enum item, y4.b dialog) {
        kotlin.jvm.internal.p.g((Object) item, "item");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        kotlin.jvm.functions.Function1 function1 = this.e;
        function1.invoke((Object) item);
        ((y4.d) dialog).dismiss();
    }

    public Object invoke(Object object, Object object2) {
        Enum item = (Enum) object;
        y4.b item2 = (y4.b) object2;
        this.a(item, item2);
        e7.E item3 = e7.E.a;
        return item3;
    }
}
