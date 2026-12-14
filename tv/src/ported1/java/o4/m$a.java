package o4;

/** SwitchTextIconSyncWrapper.kt */
public final class m$a {
    public m$a() {}

    public m$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final o4.m a(android.content.Context context, android.util.AttributeSet attributeSet, int value, int value2, CharSequence charSequence, kotlin.jvm.functions.Function1 function1, android.graphics.drawable.Drawable drawable, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, B6.a item) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) function1, "textSetter");
        kotlin.jvm.internal.p.f((Object) function12, "iconSetter");
        kotlin.jvm.internal.p.f((Object) function13, "findViewById");
        kotlin.jvm.internal.p.f((Object) item, "getParentEnabled");
        int[] array = l2.i.q;
        kotlin.jvm.internal.p.e((Object) array, "Checkable");
        o4.m$a$e item2 = new o4.m$a$e(false);
        Object object = B2.j.c(context, attributeSet, array, value, value2, (kotlin.jvm.functions.Function1) item2);
        Boolean item3 = (Boolean) object;
        if (item3 == null) {
            kotlin.jvm.internal.F item4 = new kotlin.jvm.internal.F();
            kotlin.jvm.internal.F item5 = new kotlin.jvm.internal.F();
            int[] array2 = l2.i.F5;
            kotlin.jvm.internal.p.e((Object) array2, "SyncTextForCheckableViews");
            o4.m$a$a item6 = new o4.m$a$a(item4, item5);
            B2.j.c(context, attributeSet, array2, value, value2, (kotlin.jvm.functions.Function1) item6);
            kotlin.jvm.internal.F item7 = new kotlin.jvm.internal.F();
            kotlin.jvm.internal.F item8 = new kotlin.jvm.internal.F();
            int[] array3 = l2.i.C5;
            kotlin.jvm.internal.p.e((Object) array3, "SyncIconForCheckableViews");
            o4.m$a$b item9 = new o4.m$a$b(item7, item8);
            B2.j.c(context, attributeSet, array3, value, value2, (kotlin.jvm.functions.Function1) item9);
            kotlin.jvm.internal.F item10 = new kotlin.jvm.internal.F();
            int[] array4 = l2.i.d1;
            kotlin.jvm.internal.p.e((Object) array4, "EndSwitch");
            o4.m$a$c item11 = new o4.m$a$c(item10);
            B2.j.c(context, attributeSet, array4, value, value2, (kotlin.jvm.functions.Function1) item11);
            int[] array5 = l2.i.d1;
            kotlin.jvm.internal.p.e((Object) array5, "EndSwitch");
            o4.m$a$d item12 = new o4.m$a$d(false, item10, item4, item5, charSequence, function1, item7, item8, drawable, function12, function13, item);
            Object object2 = B2.j.c(context, attributeSet, array5, value, value2, (kotlin.jvm.functions.Function1) item12);
            return (o4.m) object2;
        }
        boolean flag = item3.booleanValue();
        kotlin.jvm.internal.F item13 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item14 = new kotlin.jvm.internal.F();
        int[] array6 = l2.i.F5;
        kotlin.jvm.internal.p.e((Object) array6, "SyncTextForCheckableViews");
        o4.m$a$a item15 = new o4.m$a$a(item13, item14);
        B2.j.c(context, attributeSet, array6, value, value2, (kotlin.jvm.functions.Function1) item15);
        kotlin.jvm.internal.F item16 = new kotlin.jvm.internal.F();
        kotlin.jvm.internal.F item17 = new kotlin.jvm.internal.F();
        int[] array7 = l2.i.C5;
        kotlin.jvm.internal.p.e((Object) array7, "SyncIconForCheckableViews");
        o4.m$a$b item18 = new o4.m$a$b(item16, item17);
        B2.j.c(context, attributeSet, array7, value, value2, (kotlin.jvm.functions.Function1) item18);
        kotlin.jvm.internal.F item19 = new kotlin.jvm.internal.F();
        int[] array8 = l2.i.d1;
        kotlin.jvm.internal.p.e((Object) array8, "EndSwitch");
        o4.m$a$c item20 = new o4.m$a$c(item19);
        B2.j.c(context, attributeSet, array8, value, value2, (kotlin.jvm.functions.Function1) item20);
        int[] array9 = l2.i.d1;
        kotlin.jvm.internal.p.e((Object) array9, "EndSwitch");
        o4.m$a$d item21 = new o4.m$a$d(flag, item19, item13, item14, charSequence, function1, item16, item17, drawable, function12, function13, item);
        Object object3 = B2.j.c(context, attributeSet, array9, value, value2, (kotlin.jvm.functions.Function1) item21);
        return (o4.m) object3;
    }
}
