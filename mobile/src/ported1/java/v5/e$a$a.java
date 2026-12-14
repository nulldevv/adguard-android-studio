package v5;

/** LabelWrapper.kt */
public final class e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final t7.a j;

    public e$a$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, t7.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final v5.e a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        int value = i3.j.t3;
        String text = typedArray.getString(value);
        int value2 = i3.j.n3;
        android.content.res.ColorStateList colorStateList = typedArray.getColorStateList(value2);
        int value3 = i3.j.s3;
        android.content.Context context2 = this.e;
        int value4 = i3.b.f0;
        float value5 = com.adguard.mobile.multikit.common.ui.extension.o.c(typedArray, value3, context2, value4, 0, 8, (Object) null);
        int value6 = i3.j.m3;
        boolean flag = typedArray.getBoolean(value6, false);
        int value7 = i3.j.q3;
        int value8 = typedArray.getResourceId(value7, 0);
        int value9 = i3.j.r3;
        int value10 = typedArray.getResourceId(value9, 0);
        int value11 = i3.j.p3;
        int value12 = typedArray.getResourceId(value11, 0);
        int value13 = i3.j.o3;
        int value14 = typedArray.getResourceId(value13, 0);
        kotlin.jvm.functions.Function1 function1 = this.i;
        t7.a item = this.j;
        v5.e item2 = new v5.e(context, (CharSequence) text, colorStateList, value5, flag, value8, value10, value12, value14, function1, item);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        v5.e item = this.a(typedArray);
        return item;
    }
}
