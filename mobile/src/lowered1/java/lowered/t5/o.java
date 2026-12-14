package lowered.t5;

/** t5.o */
public abstract class o {
    public boolean e;
    public String i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    /** Lt7/a; */
    public Object o;
    /** Lkotlin/jvm/functions/Function1; */
    public Object p;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch; */
    public Object q;
    /** Ljava/lang/Boolean; */
    public Object r;
    public int s;
    public int t;

    /** i(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V */
    public abstract void i(Object arg1);

    /** <init>(ZLjava/lang/String;IIIIILkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8, Object arg9) throws Throwable {
        Object o0 = null;
        o0 = "findSwitchById";
        api.kotlin.jvm.internal.p.g(arg8, o0);
        o0 = "getParentEnabled";
        api.kotlin.jvm.internal.p.g(arg9, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t5.o) self).e = arg1;
        ((api.t5.o) self).i = arg2;
        ((api.t5.o) self).j = arg3;
        ((api.t5.o) self).k = arg4;
        ((api.t5.o) self).l = arg5;
        ((api.t5.o) self).m = arg6;
        ((api.t5.o) self).n = arg7;
        ((api.t5.o) self).o = arg9;
        arg1 = api.i3.b.p1;
        ((api.t5.o) self).s = arg1;
        arg1 = api.i3.b.q1;
        ((api.t5.o) self).t = arg1;
        ((api.t5.o) self).e(arg8);
        return;
    }

    /** a(Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.i3.e.e;
        o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i0);
        i1 = api.i3.e.f;
        arg1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(arg1, i1);
        o1 = api.android.graphics.drawable.StateListDrawable.$allocate();
        ((api.android.graphics.drawable.StateListDrawable) o1).$init();
        i2 = -16842912;
        i3 = -16842919;
        o2 = new int[] {i2, i3};
        ((api.android.graphics.drawable.StateListDrawable) o1).addState(o2, o0);
        i0 = 0x10100a0;
        o0 = new int[] {i0, i3};
        ((api.android.graphics.drawable.StateListDrawable) o1).addState(o0, arg1);
        return o1;
    }

    /** b(ZZ)V */
    public static void b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).r;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.Boolean) o0).booleanValue();
                case 2:
                    i0 = -16842910;
                    i1 = 0x101009e;
                    if (arg2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    i3 = 0x101009c;
                    i4 = 0x10100a0;
                    o2 = new int[] {i3, i4, i2};
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    arg2 = -16842912;
                    oA2 = new int[] {i3, arg2, i0};
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 16; continue; }
                case 8:
                    if (arg1 == 0) { block = 15; continue; }
                case 9:
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) o0).getThumbTintList();
                    i1 = 0;
                    o1 = null;
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.p.d(oA1);
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.n.a(oA1, o2, oA2);
                    block = 12; continue;
                case 11:
                    oA1 = o1;
                case 12:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setThumbTintList(oA1);
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) o0).getTrackTintList();
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.p.d(oA1);
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.n.a(oA1, o2, oA2);
                case 14:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setTrackTintList(o1);
                    block = 16; continue;
                case 15:
                    arg1 = ((api.t5.o) self).t;
                    ((api.t5.o) self).setTrackTintListColorByAttribute(arg1);
                    arg1 = ((api.t5.o) self).s;
                    ((api.t5.o) self).setThumbTintListColorByAttribute(arg1);
                case 16:
                    return;
            }
        }
    }

    /** c()Lkotlin/jvm/functions/Function1; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t5.o) self).p;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t5.o) self).i;
        return o0;
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.a0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch.class);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.t5.o) self).e;
                    ((api.androidx.appcompat.widget.SwitchCompat) arg1).setChecked(i0);
                    i0 = ((api.android.view.View) arg1).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.android.view.View) arg1).setTag(o0);
                    i1 = ((api.t5.o) self).n;
                    i2 = ((api.t5.o) self).j;
                    i4 = ((api.t5.o) self).k;
                    i3 = ((api.t5.o) self).l;
                    i5 = ((api.t5.o) self).m;
                    i10 = 480;
                    i11 = 0;
                    o11 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    o0 = arg1;
                    api.r5.a.b(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, o11);
                    o0 = ((api.android.view.View) arg1).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o0, o1);
                    o0 = ((api.t5.o) self).a(o0);
                    ((api.androidx.appcompat.widget.SwitchCompat) arg1).setThumbDrawable(o0);
                    o0 = ((api.t5.o) self).i;
                    ((api.android.view.View) arg1).setContentDescription(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setClickable(i0);
                    ((api.android.view.View) arg1).setLongClickable(i0);
                    ((api.t5.o) self).f(arg1);
                    ((api.t5.o) self).i(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    ((api.t5.o) self).q = arg1;
                    return;
            }
        }
    }

    /** f(Landroid/view/View;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t5.o$a.$allocate();
        ((api.t5.o$a) o0).$init();
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** g()V */
    public static void g(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).callOnClick();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).toggle();
                case 5:
                    return;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).r;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.t5.o) self).q;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(arg1);
                case 4:
                    return;
            }
        }
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.CompoundButton) o0).isChecked();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** j(Landroid/view/View$OnClickListener;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(arg1);
                case 2:
                    arg1 = ((api.t5.o) self).q;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setClickable(i0);
                case 5:
                    return;
            }
        }
    }

    /** k(Ljava/lang/Boolean;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.o) self).r = arg1;
                    o0 = ((api.t5.o) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.t5.o) self).o;
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** l(ZLkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = "onCheckChanged";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        ((api.t5.o) self).setCheckedQuietly(arg1);
        ((api.t5.o) self).setOnSwitchCheckedChangeListener(arg2);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setChecked(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.CompoundButton) o0).setOnCheckedChangeListener(o1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setChecked(arg1);
                    ((api.t5.o) self).i(o0);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object arg1) throws Throwable {
        ((api.t5.o) self).p = arg1;
        return;
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getString(arg1);
                    ((api.android.view.View) o0).setContentDescription(oA1);
                case 2:
                    return;
            }
        }
    }

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setContentDescription(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg1 == 0) { block = 9; continue; }
                case 6:
                    ((api.t5.o) self).s = arg1;
                    o1 = ((api.t5.o) self).q;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    arg1 = api.y3.j.a(o0, arg1);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setThumbTintList(oA1);
                    block = 12; continue;
                case 9:
                    arg1 = api.i3.b.p1;
                    ((api.t5.o) self).s = arg1;
                    o1 = ((api.t5.o) self).q;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = api.y3.j.a(o0, arg1);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setThumbTintList(oA1);
                case 12:
                    return;
            }
        }
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) o0).getContext();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    if (arg1 == 0) { block = 9; continue; }
                case 6:
                    ((api.t5.o) self).t = arg1;
                    o1 = ((api.t5.o) self).q;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    arg1 = api.y3.j.a(o0, arg1);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setTrackTintList(oA1);
                    block = 12; continue;
                case 9:
                    arg1 = api.i3.b.q1;
                    ((api.t5.o) self).t = arg1;
                    o1 = ((api.t5.o) self).q;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    arg1 = api.y3.j.a(o0, arg1);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setTrackTintList(oA1);
                case 12:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.o) self).q;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).toggle();
                case 2:
                    return;
            }
        }
    }
}
