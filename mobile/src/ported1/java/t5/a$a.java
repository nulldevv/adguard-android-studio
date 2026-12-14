package t5;

/** CheckBoxWrapper.kt */
public final class a$a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final t5.a a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.Z4;
        kotlin.jvm.internal.p.f((Object) array, "StartCompoundButtonWrapper");
        t5.a$a$a item = new t5.a$a$a(findViewById, context, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (t5.a) object;
    }
}
