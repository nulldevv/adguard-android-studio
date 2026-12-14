package u5;

/** ThirdBottomAnimationImageWrapper.kt */
public final class q$a {
    public q$a() {}

    public q$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final u5.q a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.V5;
        kotlin.jvm.internal.p.f((Object) array, "ThirdBottomImage");
        u5.q$a$a item = new u5.q$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (u5.q) object;
    }
}
