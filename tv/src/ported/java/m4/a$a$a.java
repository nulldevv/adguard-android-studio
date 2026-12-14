package m4;

/** EndCheckBoxWrapper.kt */
public final class a$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final android.content.Context i;
    public final B6.a j;

    public a$a$a(kotlin.jvm.functions.Function1 function1, android.content.Context context, B6.a item) {
        super(1);
        this.e = function1;
        this.i = context;
        this.j = item;
    }

    public final m4.a a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.content.Context context = this.i;
        int value = l2.h.a;
        int value2 = B2.j.b(context, 0x1010107, value, 0);
        B6.a item = this.j;
        m4.a item2 = new m4.a(typedArray, function1, value2, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        m4.a item = this.a(typedArray);
        return item;
    }
}
