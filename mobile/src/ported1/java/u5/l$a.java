package u5;

/** FourthBottomAnimationImageWrapper.kt */
public final class l$a {
    public l$a() {}

    public l$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final u5.l a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.W2;
        kotlin.jvm.internal.p.f((Object) array, "FourthBottomImage");
        u5.l$a$a item = new u5.l$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (u5.l) object;
    }
}
