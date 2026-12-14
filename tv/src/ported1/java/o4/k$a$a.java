package o4;

/** RadioWrapper.kt */
public final class k$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final android.content.Context i;
    public final B6.a j;

    public k$a$a(kotlin.jvm.functions.Function1 function1, android.content.Context context, B6.a item) {
        super(1);
        this.e = function1;
        this.i = context;
        this.j = item;
    }

    public final o4.k a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.content.Context context = this.i;
        int value = l2.h.c;
        int value2 = B2.j.b(context, 0x1010107, value, 0);
        B6.a item = this.j;
        o4.k item2 = new o4.k(typedArray, function1, value2, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        o4.k item = this.a(typedArray);
        return item;
    }
}
