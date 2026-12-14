package lowered.v5;

/** v5.b */
public final class b {
    /** Lv5/b$b; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object a;
    /** Landroid/content/res/ColorStateList; */
    public Object b;
    /** Landroid/content/res/ColorStateList; */
    public Object c;
    public float d;
    public int e;
    public int f;
    public int g;
    public boolean h;
    /** Lkotlin/jvm/functions/Function2; */
    public Object i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;
    /** Lt7/a; */
    public Object k;
    /** Landroid/widget/TextView; */
    public Object l;
    /** Ljava/lang/Boolean; */
    public Object m;
    public int n;
    public int o;
    /** Ljava/util/HashMap; */
    public Object p;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v5.b$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v5.b$b) o0).$init(o1);
        api.v5.b.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIIZIILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, float arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg11;
                    o3 = arg12;
                    o4 = arg13;
                    o5 = arg14;
                    o6 = arg15;
                    o7 = arg16;
                    o8 = "context";
                    api.kotlin.jvm.internal.p.g(arg1, o8);
                    o8 = "onBottomTextTypeChanged";
                    api.kotlin.jvm.internal.p.g(o2, o8);
                    o8 = "onBottomTextConfigured";
                    api.kotlin.jvm.internal.p.g(o3, o8);
                    o8 = "findTextViewById";
                    api.kotlin.jvm.internal.p.g(o4, o8);
                    o8 = "getParentEnabled";
                    api.kotlin.jvm.internal.p.g(o5, o8);
                    ((api.java.lang.Object) self).$init();
                    ((api.v5.b) o0).a = o1;
                    o1 = arg2;
                    ((api.v5.b) o0).b = o1;
                    o1 = arg3;
                    ((api.v5.b) o0).c = o1;
                    i1 = bits4;
                    ((api.v5.b) o0).d = Float.intBitsToFloat(i1);
                    i1 = arg5;
                    ((api.v5.b) o0).e = i1;
                    i1 = arg6;
                    ((api.v5.b) o0).f = i1;
                    i1 = arg7;
                    ((api.v5.b) o0).g = i1;
                    i1 = arg8;
                    ((api.v5.b) o0).h = i1;
                    ((api.v5.b) o0).i = o2;
                    ((api.v5.b) o0).j = o3;
                    ((api.v5.b) o0).k = o5;
                    i1 = arg9;
                    ((api.v5.b) o0).n = i1;
                    i1 = arg10;
                    ((api.v5.b) o0).o = i1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.v5.b) o0).p = o1;
                    if (o6 == null) { block = 2; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Map) o1).put(o2, o6);
                case 2:
                    if (o7 == null) { block = 4; continue; }
                case 3:
                    i2 = 1;
                    o2 = api.java.lang.Integer.valueOf(i2);
                    ((api.java.util.Map) o1).put(o2, o7);
                case 4:
                    ((api.v5.b) self).g(o4);
                    return;
            }
        }
    }

    /** a(Lv5/b;)Ljava/util/HashMap; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.v5.b) arg1).p;
        return arg1;
    }

    /** b(Lv5/b;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.v5.b) arg1).n;
        return iA0;
    }

    /** c(Lv5/b;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.v5.b) arg1).o;
        return iA0;
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.b) self).l;
                    o0 = ((api.v5.b) self).e(o0);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.v5.b) self).l;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setVisibility(arg1);
                case 4:
                    return;
                case 5:
                    o1 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) o1).$init();
                    i2 = 1;
                    ((api.android.transition.TransitionSet) o1).setOrdering(i2);
                    api.android.transition.TransitionManager.beginDelayedTransition(o0, o1);
                    o1 = ((api.v5.b) self).l;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.android.view.View) o1).setVisibility(arg1);
                case 8:
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** e(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    arg1 = ((api.android.view.View) arg1).getParent();
                case 3:
                    if (arg1 == null) { block = 6; continue; }
                case 4:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.android.view.ViewParent) arg1).getParent();
                    block = 3; continue;
                case 6:
                    i1 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.view.ViewGroup.class);
                case 8:
                    return o0;
            }
        }
    }

    /** f()V */
    public static void f(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.v5.b) self).n;
                    i1 = 0;
                    o1 = null;
                    ((api.v5.b) self).n = i1;
                    o2 = ((api.v5.b) self).l;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                    ((api.android.widget.TextView) o2).setText(o3);
                case 3:
                    i2 = 8;
                    ((api.v5.b) self).d(i2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.v5.b) self).i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function2) o2).invoke(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** g(Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.a;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.v5.b) self).d);
                    i0 = ((api.v5.b) self).n;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.v5.b) self).c;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.v5.b) self).b;
                case 4:
                    o2 = o0;
                    i4 = ((api.v5.b) self).h;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.W4.d.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.v5.b) self).f;
                    i3 = ((api.v5.b) self).g;
                    i2 = ((api.v5.b) self).e;
                    i9 = 248;
                    i10 = 0;
                    o10 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.W4.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    ((api.v5.b) self).l = arg1;
                    arg1 = ((api.v5.b) self).j;
                    o0 = api.v5.b$a.$allocate();
                    ((api.v5.b$a) o0).$init(self);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    return;
            }
        }
    }

    /** h(Ljava/lang/Boolean;)V */
    public static void h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.b) self).m = arg1;
                    o0 = ((api.v5.b) self).l;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.v5.b) self).k;
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.b) self).m;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.b) self).l;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setEnabled(arg1);
                case 4:
                    return;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int arg1) throws Throwable {
        ((api.v5.b) self).o = arg1;
        return;
    }

    /** k(II)V */
    public static void k(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.v5.b) self).a;
        oA1 = ((api.android.content.Context) o0).getText(arg1);
        o0 = "getText(...)";
        api.kotlin.jvm.internal.p.f(oA1, o0);
        ((api.v5.b) self).l(oA1, arg2);
        return;
    }

    /** l(Ljava/lang/CharSequence;I)V */
    public static void l(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.v5.b) self).n;
                    o1 = api.java.lang.Integer.valueOf(arg2);
                    o2 = ((api.v5.b) self).p;
                    ((api.java.util.Map) o2).put(o1, arg1);
                    ((api.v5.b) self).n = arg2;
                    i1 = 1;
                    if (arg2 != i1) { block = 3; continue; }
                case 1:
                    o1 = ((api.v5.b) self).c;
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    o1 = ((api.v5.b) self).b;
                    block = 4; continue;
                case 3:
                    o1 = ((api.v5.b) self).b;
                case 4:
                    o2 = ((api.v5.b) self).l;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i3 = 8;
                    ((api.android.view.View) o2).setVisibility(i3);
                case 7:
                    o2 = ((api.v5.b) self).l;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    ((api.android.widget.TextView) o2).setTextColor(o1);
                case 9:
                    o1 = ((api.v5.b) self).l;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.android.widget.TextView) o1).setText(arg1);
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    ((api.v5.b) self).d(iA1);
                    arg1 = ((api.v5.b) self).i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    oA2 = api.java.lang.Integer.valueOf(arg2);
                    ((api.kotlin.jvm.functions.Function2) arg1).invoke(o0, oA2);
                    return;
            }
        }
    }
}
