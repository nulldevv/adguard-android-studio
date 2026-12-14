package p4;

/** HideableEndAnimationImageWrapper.kt */
public final class m$a {
    public m$a() {}

    public m$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p4.m a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, B6.a getParentEnabled) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.f((Object) getParentEnabled, "getParentEnabled");
        int[] array = l2.i.T2;
        kotlin.jvm.internal.p.e((Object) array, "HideableEndImage");
        p4.m$a$a item = new p4.m$a$a(context, findViewById, getParentEnabled);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (p4.m) object;
    }
}
