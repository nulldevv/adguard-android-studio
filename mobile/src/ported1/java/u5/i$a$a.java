package u5;

/** EndDivImageWrapper.kt */
public final class i$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;

    public i$a$a(kotlin.jvm.internal.G item) {
        super(1);
        this.e = item;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.G item = this.e;
        int value = i3.j.l2;
        android.graphics.drawable.Drawable drawable = typedArray.getDrawable(value);
        item.e = drawable;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
