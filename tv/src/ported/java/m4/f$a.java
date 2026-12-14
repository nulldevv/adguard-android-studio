package m4;

/** TvSwitchWrapper.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final m4.f a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, kotlin.jvm.functions.Function1 function1, B6.a item) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) function1, "findViewById");
        kotlin.jvm.internal.p.f((Object) item, "getParentEnabled");
        kotlin.jvm.internal.E item2 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item3 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item4 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item5 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item6 = new kotlin.jvm.internal.E();
        item6.e = 1;
        kotlin.jvm.internal.F item7 = new kotlin.jvm.internal.F();
        int[] array = l2.i.W5;
        kotlin.jvm.internal.p.e((Object) array, "TvEndSwitch");
        m4.f$a$a item8 = new m4.f$a$a(item2, item4, item3, item5, item6, item7);
        B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item8);
        int[] array2 = l2.i.W5;
        kotlin.jvm.internal.p.e((Object) array2, "TvEndSwitch");
        m4.f$a$b item9 = new m4.f$a$b(item2, item4, item3, item5, item6, item7, function1, item);
        Object object = B2.j.c(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item9);
        return (m4.f) object;
    }
}
