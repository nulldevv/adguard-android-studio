package r5;

/** ProgressWrapper.kt */
public final class b$a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final r5.b a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        int[] array = i3.j.u4;
        kotlin.jvm.internal.p.f((Object) array, "Progress");
        r5.b$a$a item = new r5.b$a$a(findViewById);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (r5.b) object;
    }
}
