package v5;

/** LabelWrapper.kt */
public final class e$a {
    public e$a() {}

    public e$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final v5.e a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.l3;
        kotlin.jvm.internal.p.f((Object) array, "Label");
        v5.e$a$a item = new v5.e$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (v5.e) object;
    }
}
