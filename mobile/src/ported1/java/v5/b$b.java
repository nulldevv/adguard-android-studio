package v5;

/** BottomTextWrapper.kt */
public final class b$b {
    public b$b() {}

    public b$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final v5.b a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, t7.a item) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) function2, "onBottomTextTypeChanged");
        kotlin.jvm.internal.p.g((Object) function1, "onBottomTextConfigured");
        kotlin.jvm.internal.p.g((Object) function12, "findViewById");
        kotlin.jvm.internal.p.g((Object) item, "getParentEnabled");
        int[] array = i3.j.p;
        kotlin.jvm.internal.p.f((Object) array, "BottomText");
        v5.b$b$a item2 = new v5.b$b$a(context, function2, function1, function12, item);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        return (v5.b) object;
    }
}
