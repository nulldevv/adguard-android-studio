package r5;

/** ProgressWrapper.kt */
public final class b$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public b$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final r5.b a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        int value = i3.j.w4;
        int value2 = typedArray.getResourceId(value, 0);
        int value3 = i3.j.v4;
        int value4 = typedArray.getResourceId(value3, 0);
        return new r5.b(function1, value2, value4);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        r5.b item = this.a(typedArray);
        return item;
    }
}
