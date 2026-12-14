package B3;

/** DefaultDialogInflater.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.E e;

    public m$b(kotlin.jvm.internal.E item) {
        super(1);
        this.e = item;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.E item = this.e;
        int value = typedArray.getDimensionPixelSize(0, -2);
        item.e = value;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
