package o5;

/** ConstructExtensions.kt */
public final class e$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;

    public e$a(int value) {
        super(1);
        this.e = value;
    }

    public final Boolean a(android.content.res.TypedArray typedArray) {
        kotlin.jvm.internal.p.g((Object) typedArray, "$this$useStyledAttributes");
        int value = this.e;
        boolean flag = typedArray.getBoolean(value, false);
        return Boolean.valueOf(flag);
    }

    public Object invoke(Object object) {
        android.content.res.TypedArray typedArray = (android.content.res.TypedArray) object;
        Boolean item = this.a(typedArray);
        return item;
    }
}
