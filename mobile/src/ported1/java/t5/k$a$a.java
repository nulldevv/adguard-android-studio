package t5;

/** HybridCheckBoxWrapper.kt */
public final class k$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final android.content.Context i;
    public final t7.a j;

    public k$a$a(kotlin.jvm.functions.Function1 function1, android.content.Context context, t7.a item) {
        super(1);
        this.e = function1;
        this.i = context;
        this.j = item;
    }

    public final t5.k a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.content.Context context = this.i;
        int value = i3.i.b;
        int value2 = y3.j.c(context, 0x1010107, value, 0);
        t7.a item = this.j;
        t5.k item2 = new t5.k(typedArray, function1, value2, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        t5.k item = this.a(typedArray);
        return item;
    }
}
