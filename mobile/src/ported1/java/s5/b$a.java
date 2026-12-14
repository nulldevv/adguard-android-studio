package s5;

/** FirstBottomButtonWrapper.kt */
public final class b$a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final s5.b a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 findViewById, t7.a getParentEnabled) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) findViewById, "findViewById");
        kotlin.jvm.internal.p.g((Object) getParentEnabled, "getParentEnabled");
        int[] array = i3.j.w2;
        kotlin.jvm.internal.p.f((Object) array, "FirstBottomButton");
        s5.b$a$a item = new s5.b$a$a(context, findViewById, getParentEnabled);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item);
        return (s5.b) object;
    }
}
