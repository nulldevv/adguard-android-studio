package o4;

/** SwitchTextIconSyncWrapper.kt */
public final class m$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;
    public final kotlin.jvm.internal.F i;

    public m$a$a(kotlin.jvm.internal.F item, kotlin.jvm.internal.F item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final void a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        kotlin.jvm.internal.F item = this.e;
        int value = l2.i.H5;
        String text = typedArray.getString(value);
        item.e = text;
        kotlin.jvm.internal.F item2 = this.i;
        int value2 = l2.i.G5;
        String text2 = typedArray.getString(value2);
        item2.e = text2;
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        this.a(typedArray);
        m6.E item = m6.E.a;
        return item;
    }
}
