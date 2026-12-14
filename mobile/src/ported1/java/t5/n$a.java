package t5;

/** SwitchTextIconSyncWrapper.kt */
public final class n$a {
    public n$a() {}

    public n$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final t5.n a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, CharSequence charSequence, kotlin.jvm.functions.Function1 function1, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, t7.a item) {
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) function1, "textSetter");
        kotlin.jvm.internal.p.g((Object) function12, "iconSetter");
        kotlin.jvm.internal.p.g((Object) function13, "findViewById");
        kotlin.jvm.internal.p.g((Object) item, "getParentEnabled");
        int[] array = i3.j.H;
        kotlin.jvm.internal.p.f((Object) array, "Checkable");
        t5.n$a$e item2 = new t5.n$a$e(false);
        Object object = y3.j.d(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        Boolean item3 = (Boolean) object;
        if (item3 == null) {
            kotlin.jvm.internal.G item4 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item5 = new kotlin.jvm.internal.G();
            int[] array2 = i3.j.S5;
            kotlin.jvm.internal.p.f((Object) array2, "SyncTextForCheckableViews");
            t5.n$a$a item6 = new t5.n$a$a(item4, item5);
            y3.j.d(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item6);
            kotlin.jvm.internal.G item7 = new kotlin.jvm.internal.G();
            kotlin.jvm.internal.G item8 = new kotlin.jvm.internal.G();
            int[] array3 = i3.j.P5;
            kotlin.jvm.internal.p.f((Object) array3, "SyncIconForCheckableViews");
            t5.n$a$b item9 = new t5.n$a$b(item7, item8);
            y3.j.d(context, attributeSet, array3, value, value2, (kotlin.jvm.functions.Function1) item9);
            kotlin.jvm.internal.G item10 = new kotlin.jvm.internal.G();
            int[] array4 = i3.j.q1;
            kotlin.jvm.internal.p.f((Object) array4, "EndSwitch");
            t5.n$a$c item11 = new t5.n$a$c(item10);
            y3.j.d(context, attributeSet, array4, value, value2, (kotlin.jvm.functions.Function1) item11);
            int[] array5 = i3.j.q1;
            kotlin.jvm.internal.p.f((Object) array5, "EndSwitch");
            t5.n$a$d item12 = new t5.n$a$d(false, item10, item4, item5, charSequence, function1, item7, item8, drawable, function12, function13, item);
            Object object2 = y3.j.d(context, attributeSet, array5, value, value2, (kotlin.jvm.functions.Function1) item12);
            return (t5.n) object2;
        }
        boolean flag = item3.booleanValue();
        kotlin.jvm.internal.G item13 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item14 = new kotlin.jvm.internal.G();
        int[] array6 = i3.j.S5;
        kotlin.jvm.internal.p.f((Object) array6, "SyncTextForCheckableViews");
        t5.n$a$a item15 = new t5.n$a$a(item13, item14);
        y3.j.d(context, attributeSet, array6, value, value2, (kotlin.jvm.functions.Function1) item15);
        kotlin.jvm.internal.G item16 = new kotlin.jvm.internal.G();
        kotlin.jvm.internal.G item17 = new kotlin.jvm.internal.G();
        int[] array7 = i3.j.P5;
        kotlin.jvm.internal.p.f((Object) array7, "SyncIconForCheckableViews");
        t5.n$a$b item18 = new t5.n$a$b(item16, item17);
        y3.j.d(context, attributeSet, array7, value, value2, (kotlin.jvm.functions.Function1) item18);
        kotlin.jvm.internal.G item19 = new kotlin.jvm.internal.G();
        int[] array8 = i3.j.q1;
        kotlin.jvm.internal.p.f((Object) array8, "EndSwitch");
        t5.n$a$c item20 = new t5.n$a$c(item19);
        y3.j.d(context, attributeSet, array8, value, value2, (kotlin.jvm.functions.Function1) item20);
        int[] array9 = i3.j.q1;
        kotlin.jvm.internal.p.f((Object) array9, "EndSwitch");
        t5.n$a$d item21 = new t5.n$a$d(flag, item19, item13, item14, charSequence, function1, item16, item17, drawable, function12, function13, item);
        Object object3 = y3.j.d(context, attributeSet, array9, value, value2, (kotlin.jvm.functions.Function1) item21);
        return (t5.n) object3;
    }
}
