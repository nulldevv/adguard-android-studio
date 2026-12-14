package t5;

/** RadioWrapper.kt */
public final class l$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;
    public final android.content.Context i;
    public final t7.a j;

    public l$a$a(kotlin.jvm.functions.Function1 function1, android.content.Context context, t7.a item) {
        super(1);
        this.e = function1;
        this.i = context;
        this.j = item;
    }

    public final t5.l a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.functions.Function1 function1 = this.e;
        android.content.Context context = this.i;
        int value = i3.i.c;
        int value2 = y3.j.c(context, 0x1010107, value, 0);
        t7.a item = this.j;
        t5.l item2 = new t5.l(typedArray, function1, value2, item, (kotlin.jvm.internal.h) null);
        return item2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        t5.l item = this.a(typedArray);
        return item;
    }
}
