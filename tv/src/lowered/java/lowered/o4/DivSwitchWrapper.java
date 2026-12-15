package lowered.o4;

/** DivSwitchWrapper.kt (o4.i) */
public final class DivSwitchWrapper {
    /** Lo4/i$b; */
    public static Object G;
    /** Landroid/graphics/drawable/Drawable; */
    public Object nonActiveStartIcon;
    /** Landroid/graphics/drawable/Drawable; */
    public Object initialIcon;
    /** Lkotlin/jvm/functions/Function1; */
    public Object iconSetter;
    /** LB6/a; */
    public Object getParentEnabled;
    /** Landroid/view/View; */
    public Object switchWrapper;
    /** Ljava/lang/Boolean; */
    public Object switchWrapperCustomEnabled;
    public int divLineMarginTop;
    public int divLineMarginEnd;
    public int divLineMarginBottom;
    public int divLineColor;
    /** Landroid/graphics/drawable/Drawable; */
    public Object endWrapperBackground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object activeStartIcon;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.o4.DivSwitchWrapper$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.o4.DivSwitchWrapper$b) o0).$init(o1);
        api.o4.DivSwitchWrapper.G = o0;
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, int checked, Object switchTalkback, int switchMarginStart, int switchMarginTop, int switchMarginEnd, int switchMarginBottom, int switchVerticalGravity, int divLineMarginTop, int divLineMarginEnd, int divLineMarginBottom, int divLineColor, Object endWrapperBackground, Object activeStartIcon, Object nonActiveStartIcon, Object initialIcon, Object iconSetter, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o2 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o10 = self;
        o11 = findViewById;
        o8 = api.o4.DivSwitchWrapper$a.$allocate();
        ((api.o4.DivSwitchWrapper$a) o8).$init(o11);
        o0 = self;
        i1 = checked;
        o2 = switchTalkback;
        i3 = switchMarginStart;
        i4 = switchMarginTop;
        i5 = switchMarginEnd;
        i6 = switchMarginBottom;
        i7 = switchVerticalGravity;
        o9 = getParentEnabled;
        ((api.o4.SwitchWrapper) o0).$init(i1, o2, i3, i4, i5, i6, i7, o8, o9);
        i0 = divLineMarginTop;
        ((api.o4.DivSwitchWrapper) o10).divLineMarginTop = i0;
        i0 = divLineMarginEnd;
        ((api.o4.DivSwitchWrapper) o10).divLineMarginEnd = i0;
        i0 = divLineMarginBottom;
        ((api.o4.DivSwitchWrapper) o10).divLineMarginBottom = i0;
        i0 = divLineColor;
        ((api.o4.DivSwitchWrapper) o10).divLineColor = i0;
        o0 = endWrapperBackground;
        ((api.o4.DivSwitchWrapper) o10).endWrapperBackground = o0;
        o0 = activeStartIcon;
        ((api.o4.DivSwitchWrapper) o10).activeStartIcon = o0;
        o0 = nonActiveStartIcon;
        ((api.o4.DivSwitchWrapper) o10).nonActiveStartIcon = o0;
        o0 = initialIcon;
        ((api.o4.DivSwitchWrapper) o10).initialIcon = o0;
        o0 = iconSetter;
        ((api.o4.DivSwitchWrapper) o10).iconSetter = o0;
        o0 = getParentEnabled;
        ((api.o4.DivSwitchWrapper) o10).getParentEnabled = o0;
        ((api.o4.DivSwitchWrapper) self).u(o11);
        ((api.o4.DivSwitchWrapper) self).t(o11);
        i0 = ((api.o4.SwitchWrapper) self).isChecked();
        ((api.o4.DivSwitchWrapper) self).B(i0);
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19) throws Throwable {
        ((api.o4.DivSwitchWrapper) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18);
        return;
    }

    /** A(Lo4/i;Landroid/widget/CompoundButton;Z)V */
    public static void A(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    ((api.o4.DivSwitchWrapper) arg1).B(arg3);
                    arg1 = ((api.o4.SwitchWrapper) arg1).getOnCheckedChangeListener();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
                case 2:
                    return;
            }
        }
    }

    /** r(Lo4/i;Landroid/widget/CompoundButton;Z)V */
    public static void r(Object arg1, Object arg2, int arg3) throws Throwable {
        api.o4.DivSwitchWrapper.A(arg1, arg2, arg3);
        return;
    }

    /** s(Lo4/i;Landroid/view/View;)V */
    public static void s(Object arg1, Object arg2) throws Throwable {
        api.o4.DivSwitchWrapper.v(arg1, arg2);
        return;
    }

    /** v(Lo4/i;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, arg2);
        ((api.o4.DivSwitchWrapper) arg1).toggle();
        return;
    }

    /** B(Z)V */
    public static void B(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.DivSwitchWrapper) self).initialIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.o4.DivSwitchWrapper) self).activeStartIcon;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.o4.DivSwitchWrapper) self).nonActiveStartIcon;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = ((api.o4.DivSwitchWrapper) self).iconSetter;
                    if (checked == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o0 = o1;
                case 9:
                    ((api.kotlin.jvm.functions.Function1) o2).invoke(o0);
                    return;
            }
        }
    }

    /** h(Z)V */
    public static void h(Object self, int checked) throws Throwable {
        ((api.o4.SwitchWrapper) self).$parent$h(checked);
        checked = ((api.o4.SwitchWrapper) self).isChecked();
        ((api.o4.DivSwitchWrapper) self).B(checked);
        return;
    }

    /** i(Z)V */
    public static void i(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.o4.SwitchWrapper) self).$parent$i(enabled);
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapperCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapper;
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

    /** j(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V */
    public static void j(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = api.o4.h.$allocate();
        ((api.o4.h) o0).$init(self);
        ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
        return;
    }

    /** l(Landroid/view/View$OnClickListener;)V */
    public static void l(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(listener);
                case 2:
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
                    ((api.o4.SwitchWrapper) self).$parent$m(enabled);
                    ((api.o4.DivSwitchWrapper) self).switchWrapperCustomEnabled = enabled;
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.o4.DivSwitchWrapper) self).getParentEnabled;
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
                    ((api.o4.SwitchWrapper) self).$parent$n(resId);
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapper;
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
                    ((api.o4.SwitchWrapper) self).$parent$o(text);
                    o0 = ((api.o4.DivSwitchWrapper) self).switchWrapper;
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

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        ((api.o4.SwitchWrapper) self).setChecked(checked);
        checked = ((api.o4.SwitchWrapper) self).isChecked();
        ((api.o4.DivSwitchWrapper) self).B(checked);
        return;
    }

    /** t(Lkotlin/jvm/functions/Function1;)V */
    public static void t(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.d0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    if (findViewById == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.o4.DivSwitchWrapper) self).divLineMarginEnd;
                    i2 = ((api.o4.DivSwitchWrapper) self).divLineMarginTop;
                    i4 = ((api.o4.DivSwitchWrapper) self).divLineMarginBottom;
                    i9 = 241;
                    i10 = 0;
                    o10 = null;
                    i1 = 0;
                    o1 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    o0 = findViewById;
                    api.T3.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    i0 = ((api.o4.DivSwitchWrapper) self).divLineColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) findViewById).setBackgroundColor(i0);
                case 3:
                    return;
            }
        }
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        ((api.o4.SwitchWrapper) self).toggle();
        i0 = ((api.o4.SwitchWrapper) self).isChecked();
        ((api.o4.DivSwitchWrapper) self).B(i0);
        return;
    }

    /** u(Lkotlin/jvm/functions/Function1;)V */
    public static void u(Object self, Object findViewById) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.X;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    if (findViewById == null) { block = 3; continue; }
                case 1:
                    o0 = api.o4.g.$allocate();
                    ((api.o4.g) o0).$init(self);
                    ((api.android.view.View) findViewById).setOnClickListener(o0);
                    ((api.o4.DivSwitchWrapper) self).w(findViewById);
                    o0 = ((api.o4.DivSwitchWrapper) self).endWrapperBackground;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.android.view.View) findViewById).setBackground(o0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    findViewById = null;
                case 4:
                    ((api.o4.DivSwitchWrapper) self).switchWrapper = findViewById;
                    return;
            }
        }
    }

    /** w(Landroid/view/View;)V */
    public static void w(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.o4.DivSwitchWrapper$c.$allocate();
        ((api.o4.DivSwitchWrapper$c) o0).$init(self);
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** x(Landroid/graphics/drawable/Drawable;)V */
    public static void x(Object self, Object icon) throws Throwable {
        ((api.o4.DivSwitchWrapper) self).activeStartIcon = icon;
        return;
    }

    /** y(Landroid/graphics/drawable/Drawable;)V */
    public static void y(Object self, Object initialIcon) throws Throwable {
        ((api.o4.DivSwitchWrapper) self).initialIcon = initialIcon;
        return;
    }

    /** z(Landroid/graphics/drawable/Drawable;)V */
    public static void z(Object self, Object icon) throws Throwable {
        ((api.o4.DivSwitchWrapper) self).nonActiveStartIcon = icon;
        return;
    }
}
