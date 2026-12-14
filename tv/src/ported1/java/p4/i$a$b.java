package p4;

/** EndDivImageWrapper.kt */
public final class i$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final p4.g e;
    public final android.content.Context i;
    public final kotlin.jvm.internal.F j;
    public final kotlin.jvm.functions.Function1 k;
    public final B6.a l;

    public i$a$b(p4.g item, android.content.Context context, kotlin.jvm.internal.F item2, kotlin.jvm.functions.Function1 function1, B6.a item3) {
        super(1);
        this.e = item;
        this.i = context;
        this.j = item2;
        this.k = function1;
        this.l = item3;
    }

    public final p4.i a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        p4.g item = this.e;
        int value = l2.i.S0;
        int value2 = typedArray.getResourceId(value, 0);
        int value3 = l2.i.R0;
        int value4 = typedArray.getResourceId(value3, 0);
        int value5 = l2.i.Q0;
        int value6 = typedArray.getResourceId(value5, 0);
        int value7 = l2.i.P0;
        android.content.Context context = this.i;
        int value8 = com.adguard.mobile.multikit.common.ui.extension.p.a(typedArray, value7, context, 0);
        kotlin.jvm.internal.F item2 = this.j;
        Object object = item2.e;
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        kotlin.jvm.functions.Function1 function1 = this.k;
        B6.a item3 = this.l;
        p4.i item4 = new p4.i(item, value2, value4, value6, value8, drawable, function1, item3, (kotlin.jvm.internal.h) null);
        return item4;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        p4.i item = this.a(typedArray);
        return item;
    }
}
