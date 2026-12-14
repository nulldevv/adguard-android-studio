package m4;

/** ProgressWrapper.kt */
public final class d$a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final m4.d a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        int[] array = l2.i.h4;
        kotlin.jvm.internal.p.e((Object) array, "Progress");
        m4.d$a$a item = new m4.d$a$a(findViewById);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (m4.d) object;
    }
}
