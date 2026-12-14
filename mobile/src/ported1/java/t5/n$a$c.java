package t5;

/** SwitchTextIconSyncWrapper.kt */
public final class n$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;

    public n$a$c(kotlin.jvm.internal.G item) {
        super(1);
        this.e = item;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.G item = this.e;
        int value = i3.j.v1;
        String text = typedArray.getString(value);
        item.e = text;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        e7.E item = e7.E.a;
        return item;
    }
}
