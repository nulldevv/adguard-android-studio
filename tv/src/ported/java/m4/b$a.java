package m4;

/** EndRadioWrapper.kt */
public final class b$a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final m4.b a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.D0;
        kotlin.jvm.internal.p.e((Object) array, "EndCompoundButtonWrapper");
        m4.b$a$a item = new m4.b$a$a(findViewById, context, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (m4.b) object;
    }
}
