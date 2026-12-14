package u5;

/** MiddleAnimationImageWrapper.kt */
public final class n$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final t7.a j;

    public n$a$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, t7.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final u5.n a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        t7.a item = this.j;
        return new u5.n(typedArray, context, function1, item);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        u5.n item = this.a(typedArray);
        return item;
    }
}
