package t5;

/** SwitchTextIconSyncWrapper.kt */
public final class n$a$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public n$a$e(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        int value = i3.j.I;
        boolean flag = this.e;
        boolean flag2 = typedArray.getBoolean(value, flag);
        return Boolean.valueOf(flag2);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        Boolean item = this.a(typedArray);
        return item;
    }
}
