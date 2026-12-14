package A4;

/** DefaultDialogInflater.kt */
public final class t$f extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;

    public t$f(kotlin.jvm.internal.E item) {
        super(1);
        this.e = item;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.E item = this.e;
        int value = typedArray.getDimensionPixelSize(0, -2);
        item.e = value;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
