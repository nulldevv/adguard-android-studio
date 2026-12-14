package t5;

/** SwitchTextIconSyncWrapper.kt */
public final class n$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.internal.G i;

    public n$a$a(kotlin.jvm.internal.G item, kotlin.jvm.internal.G item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.G item = this.e;
        int value = i3.j.U5;
        String text = typedArray.getString(value);
        item.e = text;
        kotlin.jvm.internal.G item2 = this.i;
        int value2 = i3.j.T5;
        String text2 = typedArray.getString(value2);
        item2.e = text2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
