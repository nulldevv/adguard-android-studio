package p4;

/** EndDivImageWrapper.kt */
public final class i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;

    public i$a$a(kotlin.jvm.internal.F item) {
        super(1);
        this.e = item;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.F item = this.e;
        int value = l2.i.Y1;
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value);
        item.e = drawable;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
