package o5;

/** ConstructExtensions.kt */
public final class e {
    private e() {}

    public static final int a(o5.a item, android.content.Context context, android.util.AttributeSet attributeSet, int[] styleable, int value, int value2, int value3, int value4) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) styleable, "styleable");
        o5.e$a item2 = new o5.e$a(value3);
        Object object = y3.j.d(context, attributeSet, styleable, value, value2, (kotlin.jvm.functions.Function1) item2);
        Boolean item3 = (Boolean) object;
        if (item3 == null) {
            return value;
        }
        boolean flag = item3.booleanValue();
        if (!flag) {
            return value;
        }
        return value4;
    }
}
