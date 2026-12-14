package q4;

/** LabelWrapper.kt */
public final class e$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final B6.a j;

    public e$a$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, B6.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final q4.e a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        int value = l2.i.g3;
        String text = typedArray.getString(value);
        int value2 = l2.i.a3;
        android.content.res.ColorStateList colorStateList = typedArray.getColorStateList(value2);
        int value3 = l2.i.f3;
        android.content.Context context2 = this.e;
        int value4 = l2.b.T;
        float value5 = com.adguard.mobile.multikit.common.ui.extension.p.c(typedArray, value3, context2, value4, 0, 8, (Object) null);
        int value6 = l2.i.Z2;
        boolean flag = typedArray.getBoolean(value6, false);
        int value7 = l2.i.d3;
        int value8 = typedArray.getResourceId(value7, 0);
        int value9 = l2.i.e3;
        int value10 = typedArray.getResourceId(value9, 0);
        int value11 = l2.i.c3;
        int value12 = typedArray.getResourceId(value11, 0);
        int value13 = l2.i.b3;
        int value14 = typedArray.getResourceId(value13, 0);
        kotlin.jvm.functions.Function1 function1 = this.i;
        B6.a item = this.j;
        q4.e item2 = new q4.e(context, (CharSequence) text, colorStateList, value5, flag, value8, value10, value12, value14, function1, item);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        q4.e item = this.a(typedArray);
        return item;
    }
}
