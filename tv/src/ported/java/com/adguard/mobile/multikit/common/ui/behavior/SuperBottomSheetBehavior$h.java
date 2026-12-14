package com.adguard.mobile.multikit.common.ui.behavior;

/** SuperBottomSheetBehavior.kt */
public final class SuperBottomSheetBehavior$h extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.functions.Function1 i;

    public SuperBottomSheetBehavior$h(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = function1;
        this.i = function12;
    }

    public final void a(android.view.View it) {
        kotlin.jvm.internal.p.f((Object) it, "it");
        kotlin.jvm.functions.Function1 function1 = this.e;
        kotlin.jvm.functions.Function1 function12 = this.i;
        Object object = function12.invoke((Object) it);
        function1.invoke(object);
    }

    public Object invoke(Object object) {
        android.view.View view = (android.view.View) object;
        this.a(view);
        m6.E item = m6.E.a;
        return item;
    }
}
