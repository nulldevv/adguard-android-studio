package u5;

/** MiddleAnimationImageWrapper.kt */
public final class n$a {
    public n$a() {}

    public n$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final u5.n a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.u3;
        kotlin.jvm.internal.p.f((Object) array, "MiddleImage");
        u5.n$a$a item = new u5.n$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (u5.n) object;
    }
}
