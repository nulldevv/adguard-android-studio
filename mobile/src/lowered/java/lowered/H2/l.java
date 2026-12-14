package lowered.H2;

/** H2.l */
public final class l {
    public int a;
    public int b;
    /** Landroid/content/res/ColorStateList; */
    public Object c;
    /** Landroid/content/res/ColorStateList; */
    public Object d;
    public float e;
    public float f;
    public int g;
    public boolean h;
    public boolean i;
    /** Ljava/lang/CharSequence; */
    public Object j;
    /** Ljava/lang/CharSequence; */
    public Object k;
    /** Landroid/content/res/ColorStateList; */
    public Object l;
    /** Landroid/content/res/ColorStateList; */
    public Object m;
    /** Lt7/a; */
    public Object n;
    /** Landroid/widget/TextView; */
    public Object o;
    /** Landroid/widget/TextView; */
    public Object p;
    /** Ljava/lang/Boolean; */
    public Object q;
    /** Ljava/lang/Boolean; */
    public Object r;
    /** Ljava/lang/Boolean; */
    public Object s;

    /** <init>(IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int arg1, int arg2, Object arg3, Object arg4, float arg5, float arg6, int arg7, int arg8, int arg9, Object arg10, Object arg11, Object arg12, Object arg13, Object arg14, Object arg15) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        int bits6 = Float.floatToRawIntBits(arg6);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = self;
        o1 = arg14;
        o2 = arg15;
        o3 = "findTextViewById";
        api.kotlin.jvm.internal.p.g(o1, o3);
        o3 = "getParentEnabled";
        api.kotlin.jvm.internal.p.g(o2, o3);
        ((api.java.lang.Object) self).$init();
        i3 = arg1;
        ((api.H2.l) o0).a = i3;
        i3 = arg2;
        ((api.H2.l) o0).b = i3;
        o3 = arg3;
        ((api.H2.l) o0).c = o3;
        o3 = arg4;
        ((api.H2.l) o0).d = o3;
        i3 = bits5;
        ((api.H2.l) o0).e = Float.intBitsToFloat(i3);
        i3 = bits6;
        ((api.H2.l) o0).f = Float.intBitsToFloat(i3);
        i3 = arg7;
        ((api.H2.l) o0).g = i3;
        i3 = arg8;
        ((api.H2.l) o0).h = i3;
        i3 = arg9;
        ((api.H2.l) o0).i = i3;
        o3 = arg10;
        ((api.H2.l) o0).j = o3;
        o3 = arg11;
        ((api.H2.l) o0).k = o3;
        o3 = arg12;
        ((api.H2.l) o0).l = o3;
        o3 = arg13;
        ((api.H2.l) o0).m = o3;
        ((api.H2.l) o0).n = o2;
        ((api.H2.l) self).e(o1);
        ((api.H2.l) self).d(o1);
        return;
    }

    /** a(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.H2.l.h(arg1, arg2, arg3);
        return;
    }

    /** b(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.H2.l.g(arg1, arg2, arg3);
        return;
    }

    /** g(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "$listener";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        ((api.H2.l) arg1).c(arg2);
        return;
    }

    /** h(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.p.g(arg1, arg3);
        arg3 = "$listener";
        api.kotlin.jvm.internal.p.g(arg2, arg3);
        ((api.H2.l) arg1).c(arg2);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H2.l) self).s;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.H2.l) self).s;
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.p.b(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.H2.l) self).s = o0;
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o1);
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.H2.l) self).s = o0;
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                case 6:
                    return;
            }
        }
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H2.l) self).b;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.H2.l) self).f);
                    o2 = ((api.H2.l) self).d;
                    i4 = ((api.H2.l) self).i;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.W4.d.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i2 = ((api.H2.l) self).g;
                    i9 = 253;
                    i10 = 0;
                    o10 = null;
                    i3 = 0;
                    o3 = null;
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
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.H2.l) self).p = arg1;
                    arg1 = ((api.H2.l) self).k;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.H2.l) self).i(arg1);
                case 5:
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H2.l) self).a;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.H2.l) self).e);
                    o2 = ((api.H2.l) self).c;
                    i4 = ((api.H2.l) self).h;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.W4.d.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.H2.l) self).o = arg1;
                    arg1 = ((api.H2.l) self).j;
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    ((api.H2.l) self).k(arg1);
                case 5:
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.H2.l) self).o;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.H2.j.$allocate();
                    ((api.H2.j) o1).$init(self, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    o0 = ((api.H2.l) self).p;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.H2.k.$allocate();
                    ((api.H2.k) o1).$init(self, arg1);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** i(Ljava/lang/CharSequence;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summaryText";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.H2.l) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 3:
                    return;
            }
        }
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.H2.l) self).r = arg1;
                    o0 = ((api.H2.l) self).p;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.H2.l) self).n;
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

    /** k(Ljava/lang/CharSequence;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "titleText";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.H2.l) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 3:
                    return;
            }
        }
    }

    /** l(Ljava/lang/Boolean;)V */
    public static void l(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.H2.l) self).q = arg1;
                    o0 = ((api.H2.l) self).o;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.H2.l) self).n;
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

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    ((api.H2.l) o0).s = o1;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o3 = ((api.H2.l) o0).o;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o5 = ((api.H2.l) o0).c;
                    i8 = 13;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.W4.d.b(o3, i4, o5, Float.intBitsToFloat(i6), i7, i8, o9);
                case 5:
                    o10 = ((api.H2.l) o0).p;
                    if (o10 == null) { block = 12; continue; }
                case 6:
                    o12 = ((api.H2.l) o0).d;
                    i15 = 13;
                    i16 = 0;
                    o16 = null;
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    api.W4.d.b(o10, i11, o12, Float.intBitsToFloat(i13), i14, i15, o16);
                    block = 12; continue;
                case 7:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.p.b(o1, o2);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.H2.l) o0).o;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o4 = ((api.H2.l) o0).l;
                    i7 = 13;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.W4.d.b(o2, i3, o4, Float.intBitsToFloat(i5), i6, i7, o8);
                case 10:
                    o9 = ((api.H2.l) o0).p;
                    if (o9 == null) { block = 12; continue; }
                case 11:
                    o11 = ((api.H2.l) o0).m;
                    i14 = 13;
                    i15 = 0;
                    o15 = null;
                    i10 = 0;
                    o10 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    api.W4.d.b(o9, i10, o11, Float.intBitsToFloat(i12), i13, i14, o15);
                case 12:
                    return;
            }
        }
    }
}
