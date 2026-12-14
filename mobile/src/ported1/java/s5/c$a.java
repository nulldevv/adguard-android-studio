package s5;

/** SecondBottomButtonWrapper.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final s5.c a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.y4;
        kotlin.jvm.internal.p.f((Object) array, "SecondBottomButton");
        s5.c$a$a item = new s5.c$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (s5.c) object;
    }
}
