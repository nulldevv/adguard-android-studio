package m4;

/** ProgressWrapper.kt */
public final class d$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public d$a$a(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final m4.d a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        int value = l2.i.j4;
        int value2 = typedArray.getResourceId(value, 0);
        int value3 = l2.i.i4;
        int value4 = typedArray.getResourceId(value3, 0);
        return new m4.d(function1, value2, value4);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        m4.d item = this.a(typedArray);
        return item;
    }
}
