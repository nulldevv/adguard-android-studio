package u5;

/** EndAnimationImageWrapper.kt */
public final class g$a {
    public g$a() {}

    public g$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final u5.g a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.g3;
        kotlin.jvm.internal.p.f((Object) array, "HideableEndImage");
        u5.g$a$a item = new u5.g$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (u5.g) object;
    }
}
