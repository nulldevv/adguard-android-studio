package lowered.q4;

/** q4.e */
public final class e {
    /** Lq4/e$a; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object a;
    /** Ljava/lang/CharSequence; */
    public Object b;
    /** Landroid/content/res/ColorStateList; */
    public Object c;
    public float d;
    public boolean e;
    public int f;
    public int g;
    public int h;
    public int i;
    /** LB6/a; */
    public Object j;
    /** Landroid/widget/TextView; */
    public Object k;
    /** Ljava/lang/Boolean; */
    public Object l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q4.e$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q4.e$a) o0).$init(o1);
        api.q4.e.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, float arg4, int arg5, int arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "findTextViewById";
        api.kotlin.jvm.internal.p.f(arg10, o0);
        o0 = "getParentEnabled";
        api.kotlin.jvm.internal.p.f(arg11, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q4.e) self).a = arg1;
        ((api.q4.e) self).b = arg2;
        ((api.q4.e) self).c = arg3;
        ((api.q4.e) self).d = Float.intBitsToFloat(bits4);
        ((api.q4.e) self).e = arg5;
        ((api.q4.e) self).f = arg6;
        ((api.q4.e) self).g = arg7;
        ((api.q4.e) self).h = arg8;
        ((api.q4.e) self).i = arg9;
        ((api.q4.e) self).j = arg11;
        ((api.q4.e) self).a(arg10);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.C;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.q4.e) self).d);
                    o2 = ((api.q4.e) self).c;
                    i4 = ((api.q4.e) self).e;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.T3.c.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.q4.e) self).f;
                    i2 = ((api.q4.e) self).g;
                    i3 = ((api.q4.e) self).h;
                    i4 = ((api.q4.e) self).i;
                    i9 = 240;
                    i10 = 0;
                    o10 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    api.T3.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    o0 = ((api.q4.e) self).b;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 5; continue;
                case 3:
                    ((api.android.widget.TextView) arg1).setText(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    ((api.q4.e) self).k = arg1;
                    return;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.e) self).l;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.q4.e) self).k;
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

    /** c(Ljava/lang/Boolean;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.q4.e) self).l = arg1;
                    o0 = ((api.q4.e) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.q4.e) self).j;
                    arg1 = ((api.B6.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.e) self).a;
                    oA1 = ((api.android.content.Context) o0).getText(arg1);
                    ((api.q4.e) self).b = oA1;
                    o0 = ((api.q4.e) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(oA1);
                case 3:
                    oA1 = ((api.q4.e) self).k;
                    if (oA1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) oA1).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** e(Ljava/lang/CharSequence;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "labelText";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    ((api.q4.e) self).b = arg1;
                    o0 = ((api.q4.e) self).k;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 3:
                    arg1 = ((api.q4.e) self).k;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.e) self).a;
                    oA1 = api.B2.d.a(o0, arg1);
                    ((api.q4.e) self).c = oA1;
                    o0 = ((api.q4.e) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    oA1 = ((api.q4.e) self).k;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) oA1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.e) self).a;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.q4.e) self).c = oA1;
                    o0 = ((api.q4.e) self).k;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    oA1 = ((api.q4.e) self).k;
                    if (oA1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) oA1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }
}
