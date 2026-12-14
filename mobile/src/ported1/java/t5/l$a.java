package t5;

/** RadioWrapper.kt */
public final class l$a {
    public l$a() {}

    public l$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final t5.l a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.Z4;
        kotlin.jvm.internal.p.f((Object) array, "StartCompoundButtonWrapper");
        t5.l$a$a item = new t5.l$a$a(findViewById, context, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (t5.l) object;
    }
}
