package u5;

/** StartAnimationImageWrapper.kt */
public final class p$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final t7.a j;

    public p$a$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, t7.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final u5.p a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        t7.a item = this.j;
        u5.p item2 = new u5.p(typedArray, context, function1, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        u5.p item = this.a(typedArray);
        return item;
    }
}
