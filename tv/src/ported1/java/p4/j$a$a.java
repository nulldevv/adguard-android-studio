package p4;

/** FifthBottomAnimationImageWrapper.kt */
public final class j$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;
    public final kotlin.jvm.functions.Function1 i;
    public final B6.a j;

    public j$a$a(android.content.Context context, kotlin.jvm.functions.Function1 function1, B6.a item) {
        super(1);
        this.e = context;
        this.i = function1;
        this.j = item;
    }

    public final p4.j a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        android.content.Context context = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        B6.a item = this.j;
        p4.j item2 = new p4.j(typedArray, context, function1, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        p4.j item = this.a(typedArray);
        return item;
    }
}
