package com.adguard.android.ui.fragment.preferences;

/** AppDetailsFragment.kt */
public final class AppDetailsFragment$d extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final kotlin.jvm.functions.Function1 i;

    public AppDetailsFragment$d(kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12) {
        super(1);
        this.e = function1;
        this.i = function12;
    }

    public final void a(boolean flag) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        Boolean item = Boolean.valueOf(flag);
        function1.invoke((Object) item);
        kotlin.jvm.functions.Function1 function12 = this.i;
        Boolean item2 = Boolean.valueOf(flag);
        function12.invoke((Object) item2);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
