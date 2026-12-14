package p4;

/** ThirdBottomAnimationImageWrapper.kt */
public final class q$a {
    public q$a() {}

    public q$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p4.q a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.I5;
        kotlin.jvm.internal.p.e((Object) array, "ThirdBottomImage");
        p4.q$a$a item = new p4.q$a$a(context, findViewById, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (p4.q) object;
    }
}
