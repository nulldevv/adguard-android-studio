package lowered.m4;

/** TvSwitchWrapper.kt (m4.f) */
public final class TvSwitchWrapper {
    /** Lm4/f$a; */
    public static Object u;
    public int switchMarginStart;
    public int switchMarginEnd;
    public int switchMarginTop;
    public int switchMarginBottom;
    public int switchVerticalGravity;
    public String switchTalkback;
    public boolean checked;
    /** LB6/a; */
    public Object getParentEnabled;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCheckedChangeListener;
    /** Lcom/google/android/material/materialswitch/MaterialSwitch; */
    public Object switchView;
    /** Ljava/lang/Boolean; */
    public Object switchViewCustomEnabled;
    public int thumbTintAttrId;
    public int trackTintAttrId;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.m4.TvSwitchWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.m4.TvSwitchWrapper$a) o0).$init(o1);
        api.m4.TvSwitchWrapper.u = o0;
        return;
    }

    /** <init>(IIIIILjava/lang/String;Lkotlin/jvm/functions/Function1;ZLB6/a;)V */
    public static void initialize(Object self, int switchMarginStart, int switchMarginEnd, int switchMarginTop, int switchMarginBottom, int switchVerticalGravity, Object switchTalkback, Object findSwitchById, int checked, Object getParentEnabled) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.m4.TvSwitchWrapper) self).switchMarginStart = switchMarginStart;
        ((api.m4.TvSwitchWrapper) self).switchMarginEnd = switchMarginEnd;
        ((api.m4.TvSwitchWrapper) self).switchMarginTop = switchMarginTop;
        ((api.m4.TvSwitchWrapper) self).switchMarginBottom = switchMarginBottom;
        ((api.m4.TvSwitchWrapper) self).switchVerticalGravity = switchVerticalGravity;
        ((api.m4.TvSwitchWrapper) self).switchTalkback = switchTalkback;
        ((api.m4.TvSwitchWrapper) self).checked = checked;
        ((api.m4.TvSwitchWrapper) self).getParentEnabled = getParentEnabled;
        switchMarginStart = api.l2.b.b0;
        ((api.m4.TvSwitchWrapper) self).thumbTintAttrId = switchMarginStart;
        switchMarginStart = api.l2.b.c0;
        ((api.m4.TvSwitchWrapper) self).trackTintAttrId = switchMarginStart;
        ((api.m4.TvSwitchWrapper) self).f(findSwitchById);
        return;
    }

    /** <init>(IIIIILjava/lang/String;Lkotlin/jvm/functions/Function1;ZLB6/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, int arg4, int arg5, Object arg6, Object arg7, int arg8, Object arg9, int arg10, Object arg11) throws Throwable {
        Object o0 = null, o1 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg10;
                    i0 = i0 & 128;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    i9 = i0;
                    block = 3; continue;
                case 2:
                    i9 = arg8;
                case 3:
                    o1 = self;
                    i2 = arg1;
                    i3 = arg2;
                    i4 = arg3;
                    i5 = arg4;
                    i6 = arg5;
                    o7 = arg6;
                    o8 = arg7;
                    o10 = arg9;
                    ((api.m4.TvSwitchWrapper) o1).$init(i2, i3, i4, i5, i6, o7, o8, i9, o10);
                    return;
            }
        }
    }

    /** a(Lm4/f;Landroid/widget/CompoundButton;Z)V */
    public static void a(Object arg1, Object arg2, int arg3) throws Throwable {
        api.m4.TvSwitchWrapper.j(arg1, arg2, arg3);
        return;
    }

    /** b(Lm4/f;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.m4.TvSwitchWrapper) arg1).thumbTintAttrId;
        return iA0;
    }

    /** c(Lm4/f;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.m4.TvSwitchWrapper) arg1).trackTintAttrId;
        return iA0;
    }

    /** j(Lm4/f;Landroid/widget/CompoundButton;Z)V */
    public static void j(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    arg1 = ((api.m4.TvSwitchWrapper) arg1).onCheckedChangeListener;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                case 2:
                    return;
            }
        }
    }

    /** d(Landroid/widget/CompoundButton;Z)V */
    public static void d(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.android.widget.CompoundButton) arg1).setChecked(arg2);
        ((api.android.widget.CompoundButton) arg1).jumpDrawablesToCurrentState();
        return;
    }

    /** e(ZZ)V */
    public static void e(Object self, int gainFocus, int isParentEnabled) throws Throwable {
        Object o0 = null, o5 = null, o6 = null, o8 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchViewCustomEnabled;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    isParentEnabled = ((api.java.lang.Boolean) o0).booleanValue();
                case 2:
                    i0 = -16842910;
                    i1 = 0x101009e;
                    if (isParentEnabled == 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                    block = 5; continue;
                case 4:
                    i2 = i0;
                case 5:
                    i3 = 0x101009c;
                    i4 = 0x10100a0;
                    o9 = new int[] {i3, i4, i2};
                    if (isParentEnabled == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    isParentEnabled = -16842912;
                    o10 = new int[] {i3, isParentEnabled, i0};
                    oA2 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (oA2 == null) { block = 9; continue; }
                case 8:
                    o0 = api.m4.View$b.$allocate();
                    o5 = o0;
                    o6 = oA2;
                    i7 = gainFocus;
                    o8 = oA2;
                    o11 = self;
                    ((api.m4.View$b) o5).$init(o6, i7, o8, o9, o10, o11);
                    api.androidx.core.view.OneShotPreDrawListener.add(oA2, o0);
                case 9:
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.W;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.com.google.android.material.materialswitch.MaterialSwitch.class);
                    if (findViewById == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.m4.TvSwitchWrapper) self).checked;
                    ((api.androidx.appcompat.widget.SwitchCompat) findViewById).setChecked(i0);
                    i1 = ((api.m4.TvSwitchWrapper) self).switchVerticalGravity;
                    i2 = ((api.m4.TvSwitchWrapper) self).switchMarginStart;
                    i3 = ((api.m4.TvSwitchWrapper) self).switchMarginEnd;
                    i4 = ((api.m4.TvSwitchWrapper) self).switchMarginTop;
                    i5 = ((api.m4.TvSwitchWrapper) self).switchMarginBottom;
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
                    o0 = findViewById;
                    api.m4.Extensions.b(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, o11);
                    o0 = ((api.m4.TvSwitchWrapper) self).switchTalkback;
                    ((api.android.view.View) findViewById).setContentDescription(o0);
                    ((api.m4.TvSwitchWrapper) self).i(findViewById);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    findViewById = null;
                case 3:
                    ((api.m4.TvSwitchWrapper) self).switchView = findViewById;
                    return;
            }
        }
    }

    /** g(Z)V */
    public static void g(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.CompoundButton) o0).setOnCheckedChangeListener(o1);
                    ((api.m4.TvSwitchWrapper) self).d(o0, checked);
                    ((api.m4.TvSwitchWrapper) self).i(o0);
                case 2:
                    return;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchViewCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(enabled);
                case 4:
                    return;
            }
        }
    }

    /** i(Lcom/google/android/material/materialswitch/MaterialSwitch;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.m4.e.$allocate();
        ((api.m4.e) o0).$init(self);
        ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
        return;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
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

    /** k(Lkotlin/jvm/functions/Function1;)V */
    public static void k(Object self, Object listener) throws Throwable {
        ((api.m4.TvSwitchWrapper) self).onCheckedChangeListener = listener;
        return;
    }

    /** l(Landroid/view/View$OnClickListener;)V */
    public static void l(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(listener);
                case 2:
                    listener = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (listener != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) listener).setClickable(i0);
                case 5:
                    return;
            }
        }
    }

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.m4.TvSwitchWrapper) self).switchViewCustomEnabled = enabled;
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.m4.TvSwitchWrapper) self).getParentEnabled;
                    enabled = ((api.B6.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** n(I)V */
    public static void n(Object self, int resId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.android.view.View) o0).getContext();
                    oA1 = ((api.android.content.Context) o1).getString(resId);
                    ((api.android.view.View) o0).setContentDescription(oA1);
                case 2:
                    return;
            }
        }
    }

    /** o(Ljava/lang/String;)V */
    public static void o(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setContentDescription(text);
                case 3:
                    return;
            }
        }
    }

    /** p(I)V */
    public static void p(Object self, int attrId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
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
                    if (attrId == 0) { block = 9; continue; }
                case 6:
                    ((api.m4.TvSwitchWrapper) self).thumbTintAttrId = attrId;
                    o1 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    attrId = api.B2.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) o1).setThumbTintList(oA1);
                    block = 12; continue;
                case 9:
                    attrId = api.l2.b.b0;
                    ((api.m4.TvSwitchWrapper) self).thumbTintAttrId = attrId;
                    o1 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    attrId = api.B2.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) o1).setThumbTintList(oA1);
                case 12:
                    return;
            }
        }
    }

    /** q(I)V */
    public static void q(Object self, int attrId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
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
                    if (attrId == 0) { block = 9; continue; }
                case 6:
                    ((api.m4.TvSwitchWrapper) self).trackTintAttrId = attrId;
                    o1 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    attrId = api.B2.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) o1).setTrackTintList(oA1);
                    block = 12; continue;
                case 9:
                    attrId = api.l2.b.c0;
                    ((api.m4.TvSwitchWrapper) self).trackTintAttrId = attrId;
                    o1 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    attrId = api.B2.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.com.google.android.material.materialswitch.MaterialSwitch) o1).setTrackTintList(oA1);
                case 12:
                    return;
            }
        }
    }

    /** r(ZLkotlin/jvm/functions/Function1;)V */
    public static void r(Object self, int checked, Object onCheckChanged) throws Throwable {
        Object o0 = null;
        o0 = "onCheckChanged";
        api.kotlin.jvm.internal.Intrinsics.f(onCheckChanged, o0);
        ((api.m4.TvSwitchWrapper) self).g(checked);
        ((api.m4.TvSwitchWrapper) self).k(onCheckChanged);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int p0) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setChecked(p0);
                case 3:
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
                    o0 = ((api.m4.TvSwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).toggle();
                case 2:
                    return;
            }
        }
    }
}
