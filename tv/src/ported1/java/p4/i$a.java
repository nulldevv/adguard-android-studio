package p4;

/** EndDivImageWrapper.kt */
public final class i$a {
    public i$a() {}

    public i$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final p4.i a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, B6.a item) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) function1, "findAnimationViewById");
        kotlin.jvm.internal.p.f((Object) function12, "findViewById");
        kotlin.jvm.internal.p.f((Object) item, "getParentEnabled");
        kotlin.jvm.internal.F item2 = new kotlin.jvm.internal.F();
        int[] array = l2.i.X1;
        kotlin.jvm.internal.p.e((Object) array, "EndWrapper");
        p4.i$a$a item3 = new p4.i$a$a(item2);
        B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item3);
        p4.g$a item4 = p4.g.x;
        p4.g item5 = item4.a(context, attributeSet, value, value2, function1, item);
        int[] array2 = l2.i.O0;
        kotlin.jvm.internal.p.e((Object) array2, "EndDivLine");
        p4.i$a$b item6 = new p4.i$a$b(item5, context, item2, function12, item);
        Object object = B2.j.c(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item6);
        return (p4.i) object;
    }
}
