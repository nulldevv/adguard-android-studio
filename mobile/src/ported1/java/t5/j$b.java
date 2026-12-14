package t5;

/** DivSwitchWrapper.kt */
public final class j$b {
    public j$b() {}

    public j$b(kotlin.jvm.internal.h item) {
        this();
    }

    public final t5.j a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function1, kotlin.jvm.functions.Function1 function12, t7.a item) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) function1, "iconSetter");
        kotlin.jvm.internal.p.g((Object) function12, "findViewById");
        kotlin.jvm.internal.p.g((Object) item, "getParentEnabled");
        int[] array = i3.j.H;
        kotlin.jvm.internal.p.f((Object) array, "Checkable");
        t5.j$b$e item2 = new t5.j$b$e(false);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        Boolean item3 = (Boolean) object;
        if (item3 == null) {
            kotlin.jvm.internal.E item4 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item5 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item6 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item7 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.E item8 = new kotlin.jvm.internal.E();
            kotlin.jvm.internal.G item9 = new kotlin.jvm.internal.G();
            int[] array2 = i3.j.q1;
            kotlin.jvm.internal.p.f((Object) array2, "EndSwitch");
            t5.j$b$a item10 = new t5.j$b$a(item4, item5, item6, item7, item8, item9);
            y3.j.d(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item10);
            kotlin.jvm.internal.G item11 = new kotlin.jvm.internal.G();
            int[] array3 = i3.j.k2;
            kotlin.jvm.internal.p.f((Object) array3, "EndWrapper");
            t5.j$b$b item12 = new t5.j$b$b(item11);
            y3.j.d(context, attributeSet, array3, value, value2, (kotlin.jvm.functions.Function1) item12);
            kotlin.jvm.internal.G item13 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item14 = new kotlin.jvm.internal.G();
            int[] array4 = i3.j.P5;
            kotlin.jvm.internal.p.f((Object) array4, "SyncIconForCheckableViews");
            t5.j$b$c item15 = new t5.j$b$c(item13, item14);
            y3.j.d(context, attributeSet, array4, value, value2, (kotlin.jvm.functions.Function1) item15);
            int[] array5 = i3.j.b1;
            kotlin.jvm.internal.p.f((Object) array5, "EndDivLine");
            t5.j$b$d item16 = new t5.j$b$d(false, item9, item4, item5, item6, item7, item8, context, item11, item13, item14, drawable, function1, function12, item);
            Object object2 = y3.j.d(context, attributeSet, array5, value, value2, (kotlin.jvm.functions.Function1) item16);
            return (t5.j) object2;
        }
        boolean flag = item3.booleanValue();
        kotlin.jvm.internal.E item17 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item18 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item19 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item20 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.E item21 = new kotlin.jvm.internal.E();
        kotlin.jvm.internal.G item22 = new kotlin.jvm.internal.G();
        int[] array6 = i3.j.q1;
        kotlin.jvm.internal.p.f((Object) array6, "EndSwitch");
        t5.j$b$a item23 = new t5.j$b$a(item17, item18, item19, item20, item21, item22);
        y3.j.d(context, attributeSet, array6, value, value2, (kotlin.jvm.functions.Function1) item23);
        kotlin.jvm.internal.G item24 = new kotlin.jvm.internal.G();
        int[] array7 = i3.j.k2;
        kotlin.jvm.internal.p.f((Object) array7, "EndWrapper");
        t5.j$b$b item25 = new t5.j$b$b(item24);
        y3.j.d(context, attributeSet, array7, value, value2, (kotlin.jvm.functions.Function1) item25);
        kotlin.jvm.internal.G item26 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item27 = new kotlin.jvm.internal.G();
        int[] array8 = i3.j.P5;
        kotlin.jvm.internal.p.f((Object) array8, "SyncIconForCheckableViews");
        t5.j$b$c item28 = new t5.j$b$c(item26, item27);
        y3.j.d(context, attributeSet, array8, value, value2, (kotlin.jvm.functions.Function1) item28);
        int[] array9 = i3.j.b1;
        kotlin.jvm.internal.p.f((Object) array9, "EndDivLine");
        t5.j$b$d item29 = new t5.j$b$d(flag, item22, item17, item18, item19, item20, item21, context, item24, item26, item27, drawable, function1, function12, item);
        Object object3 = y3.j.d(context, attributeSet, array9, value, value2, (kotlin.jvm.functions.Function1) item29);
        return (t5.j) object3;
    }
}
