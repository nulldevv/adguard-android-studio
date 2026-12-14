package p4;

/** FifthBottomAnimationImageWrapper.kt */
public final class j$a {
    public j$a() {}

    public j$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p4.j a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.Z1;
        kotlin.jvm.internal.p.e((Object) array, "FifthBottomImage");
        p4.j$a$a item = new p4.j$a$a(context, findViewById, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (p4.j) object;
    }
}
