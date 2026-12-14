package u5;

/** EndDivImageWrapper.kt */
public final class i$a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final u5.g e;
    public final android.content.Context i;
    public final kotlin.jvm.internal.G j;
    public final kotlin.jvm.functions.Function1 k;
    public final t7.a l;

    public i$a$b(u5.g item, android.content.Context context, kotlin.jvm.internal.G item2, kotlin.jvm.functions.Function1 function1, t7.a item3) {
        super(1);
        this.e = item;
        this.i = context;
        this.j = item2;
        this.k = function1;
        this.l = item3;
    }

    public final u5.i a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        u5.g item = this.e;
        int value = i3.j.f1;
        int value2 = typedArray.getResourceId(value, 0);
        int value3 = i3.j.e1;
        int value4 = typedArray.getResourceId(value3, 0);
        int value5 = i3.j.d1;
        int value6 = typedArray.getResourceId(value5, 0);
        int value7 = i3.j.c1;
        android.content.Context context = this.i;
        int value8 = com.adguard.mobile.multikit.common.ui.extension.o.a(typedArray, value7, context, 0);
        kotlin.jvm.internal.G item2 = this.j;
        Object object = item2.e;
        android.graphics.drawable.Drawable drawable = (android.graphics.drawable.Drawable) object;
        kotlin.jvm.functions.Function1 function1 = this.k;
        t7.a item3 = this.l;
        u5.i item4 = new u5.i(item, value2, value4, value6, value8, drawable, function1, item3, (kotlin.jvm.internal.h) null);
        return item4;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        u5.i item = this.a(typedArray);
        return item;
    }
}
