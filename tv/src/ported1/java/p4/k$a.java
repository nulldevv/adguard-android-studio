package p4;

/** FirstBottomAnimationImageWrapper.kt */
public final class k$a {
    public k$a() {}

    public k$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p4.k a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.z2;
        kotlin.jvm.internal.p.e((Object) array, "FirstBottomImage");
        p4.k$a$a item = new p4.k$a$a(context, findViewById, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (p4.k) object;
    }
}
