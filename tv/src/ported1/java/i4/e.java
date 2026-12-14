package i4;

/** ConstructExtensions.kt */
public final class e {
    private e() {}

    public static final int a(i4.a item, android.content.Context context, android.util.AttributeSet attributeSet, int[] styleable, int value, int value2, int value3, int value4) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) styleable, "styleable");
        i4.e$a item2 = new i4.e$a(value3);
        Object object = B2.j.c(context, attributeSet, styleable, value, value2, (kotlin.jvm.functions.Function1) item2);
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
