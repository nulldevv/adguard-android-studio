package o4;

/** DivSwitchWrapper.kt */
public final class i$b {
    public i$b() {}

    public i$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final o4.i a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, B6.a item) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) function1, "iconSetter");
        kotlin.jvm.internal.p.f((Object) function12, "findViewById");
        kotlin.jvm.internal.p.f((Object) item, "getParentEnabled");
        int[] array = l2.i.q;
        kotlin.jvm.internal.p.e((Object) array, "Checkable");
        o4.i$b$e item2 = new o4.i$b$e(false);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        Boolean item3 = (Boolean) object;
        if (item3 == null) {
            kotlin.jvm.internal.E item4 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item5 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item6 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item7 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item8 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.F item9 = new kotlin.jvm.internal.F();
            int[] array2 = l2.i.d1;
            kotlin.jvm.internal.p.e((Object) array2, "EndSwitch");
            o4.i$b$a item10 = new o4.i$b$a(item4, item5, item6, item7, item8, item9);
            B2.j.c(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item10);
            kotlin.jvm.internal.F item11 = new kotlin.jvm.internal.F();
            int[] array3 = l2.i.X1;
            kotlin.jvm.internal.p.e((Object) array3, "EndWrapper");
            o4.i$b$b item12 = new o4.i$b$b(item11);
            B2.j.c(context, attributeSet, array3, value, value2, (kotlin.jvm.functions.Function1) item12);
            kotlin.jvm.internal.F item13 = new kotlin.jvm.internal.F();
            kotlin.jvm.internal.F item14 = new kotlin.jvm.internal.F();
            int[] array4 = l2.i.C5;
            kotlin.jvm.internal.p.e((Object) array4, "SyncIconForCheckableViews");
            o4.i$b$c item15 = new o4.i$b$c(item13, item14);
            B2.j.c(context, attributeSet, array4, value, value2, (kotlin.jvm.functions.Function1) item15);
            int[] array5 = l2.i.O0;
            kotlin.jvm.internal.p.e((Object) array5, "EndDivLine");
            o4.i$b$d item16 = new o4.i$b$d(false, item9, item4, item5, item6, item7, item8, context, item11, item13, item14, drawable, function1, function12, item);
            Object object2 = B2.j.c(context, attributeSet, array5, value, value2, (kotlin.jvm.functions.Function1) item16);
            return (o4.i) object2;
        }
        boolean flag = item3.booleanValue();
        kotlin.jvm.internal.E item17 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item18 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item19 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item20 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item21 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.F item22 = new kotlin.jvm.internal.F();
        int[] array6 = l2.i.d1;
        kotlin.jvm.internal.p.e((Object) array6, "EndSwitch");
        o4.i$b$a item23 = new o4.i$b$a(item17, item18, item19, item20, item21, item22);
        B2.j.c(context, attributeSet, array6, value, value2, (kotlin.jvm.functions.Function1) item23);
        kotlin.jvm.internal.F item24 = new kotlin.jvm.internal.F();
        int[] array7 = l2.i.X1;
        kotlin.jvm.internal.p.e((Object) array7, "EndWrapper");
        o4.i$b$b item25 = new o4.i$b$b(item24);
        B2.j.c(context, attributeSet, array7, value, value2, (kotlin.jvm.functions.Function1) item25);
        kotlin.jvm.internal.F item26 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item27 = new kotlin.jvm.internal.F();
        int[] array8 = l2.i.C5;
        kotlin.jvm.internal.p.e((Object) array8, "SyncIconForCheckableViews");
        o4.i$b$c item28 = new o4.i$b$c(item26, item27);
        B2.j.c(context, attributeSet, array8, value, value2, (kotlin.jvm.functions.Function1) item28);
        int[] array9 = l2.i.O0;
        kotlin.jvm.internal.p.e((Object) array9, "EndDivLine");
        o4.i$b$d item29 = new o4.i$b$d(flag, item22, item17, item18, item19, item20, item21, context, item24, item26, item27, drawable, function1, function12, item);
        Object object3 = B2.j.c(context, attributeSet, array9, value, value2, (kotlin.jvm.functions.Function1) item29);
        return (o4.i) object3;
    }
}
