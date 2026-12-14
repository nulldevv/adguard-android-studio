package v5;

/** EditWrapper.kt */
public final class d$a {
    public d$a() {}

    public d$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final v5.d a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 onEditTextConfigured, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) onEditTextConfigured, "onEditTextConfigured");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.E0;
        kotlin.jvm.internal.p.f((Object) array, "Edit");
        v5.d$a$a item = new v5.d$a$a(context, onEditTextConfigured, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (v5.d) object;
    }
}
