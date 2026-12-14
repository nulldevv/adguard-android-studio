package q4;

/** BottomTextWrapper.kt */
public final class b$b {
    public b$b() {}

    public b$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final q4.b a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, B6.a item) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) function2, "onBottomTextTypeChanged");
        kotlin.jvm.internal.p.f((Object) function1, "onBottomTextConfigured");
        kotlin.jvm.internal.p.f((Object) function12, "findViewById");
        kotlin.jvm.internal.p.f((Object) item, "getParentEnabled");
        int[] array = l2.i.d;
        kotlin.jvm.internal.p.e((Object) array, "BottomText");
        q4.b$b$a item2 = new q4.b$b$a(context, function2, function1, function12, item);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        return (q4.b) object;
    }
}
