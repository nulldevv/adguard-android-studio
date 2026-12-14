package com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text;

/** MiddleTextBlockWrapper.kt */
public final class b$b$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final t7.a j;

    public b$b$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, t7.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        t7.a item = this.j;
        com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b item2 = new com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b(typedArray, context, function1, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        com.adguard.mobile.multikit.common.ui.view.construct.wrapper.text.b item = this.a(typedArray);
        return item;
    }
}
