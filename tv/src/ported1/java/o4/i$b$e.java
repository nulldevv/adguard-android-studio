package o4;

/** DivSwitchWrapper.kt */
public final class i$b$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final boolean e;

    public i$b$e(boolean flag) {
        super(1);
        this.e = flag;
    }

    public final Boolean a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.f((Object) typedArray, "$this$useStyledAttributes");
        int value = l2.i.r;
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
