package q4;

/** LabelWrapper.kt */
public final class e$a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final q4.e a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.Y2;
        kotlin.jvm.internal.p.e((Object) array, "Label");
        q4.e$a$a item = new q4.e$a$a(context, findViewById, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (q4.e) object;
    }
}
