package u5;

/** EndDivImageWrapper.kt */
public final class i$a {
    public i$a() {}

    public i$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final u5.i a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, t7.a item) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) function1, "findAnimationViewById");
        kotlin.jvm.internal.p.g((Object) function12, "findViewById");
        kotlin.jvm.internal.p.g((Object) item, "getParentEnabled");
        kotlin.jvm.internal.G item2 = new kotlin.jvm.internal.G();
        int[] array = i3.j.k2;
        kotlin.jvm.internal.p.f((Object) array, "EndWrapper");
        u5.i$a$a item3 = new u5.i$a$a(item2);
        y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item3);
        u5.g$a item4 = u5.g.x;
        u5.g item5 = item4.a(context, attributeSet, value, value2, function1, item);
        int[] array2 = i3.j.b1;
        kotlin.jvm.internal.p.f((Object) array2, "EndDivLine");
        u5.i$a$b item6 = new u5.i$a$b(item5, context, item2, function12, item);
        Object object = y3.j.d(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item6);
        return (u5.i) object;
    }
}
