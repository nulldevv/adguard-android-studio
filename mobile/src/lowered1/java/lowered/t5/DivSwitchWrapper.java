package lowered.t5;

/** DivSwitchWrapper.kt (t5.j) */
public final class DivSwitchWrapper {
    /** Lt5/j$b; */
    public static Object G;
    /** Landroid/graphics/drawable/Drawable; */
    public Object nonActiveStartIcon;
    /** Landroid/graphics/drawable/Drawable; */
    public Object initialIcon;
    /** Lkotlin/jvm/functions/Function1; */
    public Object iconSetter;
    /** Lt7/a; */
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
        o0 = api.t5.DivSwitchWrapper$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.t5.DivSwitchWrapper$b) o0).$init(o1);
        api.t5.DivSwitchWrapper.G = o0;
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int checked, Object switchTalkback, int switchMarginStart, int switchMarginTop, int switchMarginEnd, int switchMarginBottom, int switchVerticalGravity, int divLineMarginTop, int divLineMarginEnd, int divLineMarginBottom, int divLineColor, Object endWrapperBackground, Object activeStartIcon, Object nonActiveStartIcon, Object initialIcon, Object iconSetter, Object findViewById, Object getParentEnabled) throws Throwable {
        Object o0 = null, o2 = null, o8 = null, o9 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o10 = self;
        o11 = findViewById;
        o8 = api.t5.DivSwitchWrapper$a.$allocate();
        ((api.t5.DivSwitchWrapper$a) o8).$init(o11);
        o0 = self;
        i1 = checked;
        o2 = switchTalkback;
        i3 = switchMarginStart;
        i4 = switchMarginTop;
        i5 = switchMarginEnd;
        i6 = switchMarginBottom;
        i7 = switchVerticalGravity;
        o9 = getParentEnabled;
        ((api.t5.SwitchWrapper) o0).$init(i1, o2, i3, i4, i5, i6, i7, o8, o9);
        i0 = divLineMarginTop;
        ((api.t5.DivSwitchWrapper) o10).divLineMarginTop = i0;
        i0 = divLineMarginEnd;
        ((api.t5.DivSwitchWrapper) o10).divLineMarginEnd = i0;
        i0 = divLineMarginBottom;
        ((api.t5.DivSwitchWrapper) o10).divLineMarginBottom = i0;
        i0 = divLineColor;
        ((api.t5.DivSwitchWrapper) o10).divLineColor = i0;
        o0 = endWrapperBackground;
        ((api.t5.DivSwitchWrapper) o10).endWrapperBackground = o0;
        o0 = activeStartIcon;
        ((api.t5.DivSwitchWrapper) o10).activeStartIcon = o0;
        o0 = nonActiveStartIcon;
        ((api.t5.DivSwitchWrapper) o10).nonActiveStartIcon = o0;
        o0 = initialIcon;
        ((api.t5.DivSwitchWrapper) o10).initialIcon = o0;
        o0 = iconSetter;
        ((api.t5.DivSwitchWrapper) o10).iconSetter = o0;
        o0 = getParentEnabled;
        ((api.t5.DivSwitchWrapper) o10).getParentEnabled = o0;
        ((api.t5.DivSwitchWrapper) self).q(o11);
        ((api.t5.DivSwitchWrapper) self).p(o11);
        i0 = ((api.t5.SwitchWrapper) self).isChecked();
        ((api.t5.DivSwitchWrapper) self).z(i0);
        return;
    }

    /** <init>(ZLjava/lang/String;IIIIIIIIILandroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, Object arg12, Object arg13, Object arg14, Object arg15, Object arg16, Object arg17, Object arg18, Object arg19) throws Throwable {
        ((api.t5.DivSwitchWrapper) self).$init(arg1, arg2, arg3, arg4, arg5, arg6, arg7, arg8, arg9, arg10, arg11, arg12, arg13, arg14, arg15, arg16, arg17, arg18);
        return;
    }

    /** m(Lt5/j;Landroid/view/View;)V */
    public static void m(Object arg1, Object arg2) throws Throwable {
        api.t5.DivSwitchWrapper.v(arg1, arg2);
        return;
    }

    /** n(Lt5/j;Landroid/widget/CompoundButton;Z)V */
    public static void n(Object arg1, Object arg2, int arg3) throws Throwable {
        api.t5.DivSwitchWrapper.y(arg1, arg2, arg3);
        return;
    }

    /** o(Lt5/j;Landroid/view/View;)V */
    public static void o(Object arg1, Object arg2) throws Throwable {
        api.t5.DivSwitchWrapper.r(arg1, arg2);
        return;
    }

    /** r(Lt5/j;Landroid/view/View;)V */
    public static void r(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t5.DivSwitchWrapper) arg1).toggle();
        return;
    }

    /** v(Lt5/j;Landroid/view/View;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        arg2 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        ((api.t5.DivSwitchWrapper) arg1).toggle();
        return;
    }

    /** y(Lt5/j;Landroid/widget/CompoundButton;Z)V */
    public static void y(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "<anonymous parameter 0>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    ((api.t5.DivSwitchWrapper) arg1).z(arg3);
                    arg1 = ((api.t5.SwitchWrapper) arg1).getOnCheckedChangeListener();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.lang.Boolean.valueOf(arg3);
                    ((api.kotlin.jvm.functions.Function1) arg1).invoke(arg2);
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
                    ((api.t5.SwitchWrapper) self).$parent$h(enabled);
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapperCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapper;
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

    /** i(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = api.t5.h.$allocate();
        ((api.t5.h) o0).$init(self);
        ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
        return;
    }

    /** j(Landroid/view/View$OnClickListener;)V */
    public static void j(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapper;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(listener);
                case 2:
                    return;
            }
        }
    }

    /** k(Ljava/lang/Boolean;)V */
    public static void k(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.SwitchWrapper) self).$parent$k(enabled);
                    ((api.t5.DivSwitchWrapper) self).switchWrapperCustomEnabled = enabled;
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.t5.DivSwitchWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** p(Lkotlin/jvm/functions/Function1;)V */
    public static void p(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.e0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    if (findViewById == null) { block = 3; continue; }
                case 1:
                    i3 = ((api.t5.DivSwitchWrapper) self).divLineMarginEnd;
                    i2 = ((api.t5.DivSwitchWrapper) self).divLineMarginTop;
                    i4 = ((api.t5.DivSwitchWrapper) self).divLineMarginBottom;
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
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    i0 = ((api.t5.DivSwitchWrapper) self).divLineColor;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    ((api.android.view.View) findViewById).setBackgroundColor(i0);
                case 3:
                    return;
            }
        }
    }

    /** q(Lkotlin/jvm/functions/Function1;)V */
    public static void q(Object self, Object findViewById) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.b0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.android.view.View.class);
                    if (findViewById == null) { block = 3; continue; }
                case 1:
                    o0 = api.t5.g.$allocate();
                    ((api.t5.g) o0).$init(self);
                    ((api.android.view.View) findViewById).setOnClickListener(o0);
                    ((api.t5.DivSwitchWrapper) self).s(findViewById);
                    o0 = ((api.t5.DivSwitchWrapper) self).endWrapperBackground;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.android.view.View) findViewById).setBackground(o0);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    findViewById = null;
                case 4:
                    ((api.t5.DivSwitchWrapper) self).switchWrapper = findViewById;
                    return;
            }
        }
    }

    /** s(Landroid/view/View;)V */
    public static void s(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t5.DivSwitchWrapper$c.$allocate();
        ((api.t5.DivSwitchWrapper$c) o0).$init(self);
        ((api.android.view.View) arg1).setAccessibilityDelegate(o0);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        ((api.t5.SwitchWrapper) self).setChecked(checked);
        checked = ((api.t5.SwitchWrapper) self).isChecked();
        ((api.t5.DivSwitchWrapper) self).z(checked);
        return;
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int checked) throws Throwable {
        ((api.t5.SwitchWrapper) self).setCheckedQuietly2(checked);
        checked = ((api.t5.SwitchWrapper) self).isChecked();
        ((api.t5.DivSwitchWrapper) self).z(checked);
        return;
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int resId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.SwitchWrapper) self).setSwitchTalkback2(resId);
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapper;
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

    /** setSwitchTalkback(Ljava/lang/String;)V */
    public static void setSwitchTalkback2(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.SwitchWrapper) self).setSwitchTalkback2(text);
                    o0 = ((api.t5.DivSwitchWrapper) self).switchWrapper;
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

    /** t(Landroid/graphics/drawable/Drawable;)V */
    public static void t(Object self, Object icon) throws Throwable {
        ((api.t5.DivSwitchWrapper) self).activeStartIcon = icon;
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        ((api.t5.SwitchWrapper) self).toggle();
        i0 = ((api.t5.SwitchWrapper) self).isChecked();
        ((api.t5.DivSwitchWrapper) self).z(i0);
        return;
    }

    /** u()V */
    public static void u(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.t5.i.$allocate();
        ((api.t5.i) o0).$init(self);
        ((api.t5.DivSwitchWrapper) self).j(o0);
        return;
    }

    /** w(Landroid/graphics/drawable/Drawable;)V */
    public static void w(Object self, Object initialIcon) throws Throwable {
        ((api.t5.DivSwitchWrapper) self).initialIcon = initialIcon;
        return;
    }

    /** x(Landroid/graphics/drawable/Drawable;)V */
    public static void x(Object self, Object icon) throws Throwable {
        ((api.t5.DivSwitchWrapper) self).nonActiveStartIcon = icon;
        return;
    }

    /** z(Z)V */
    public static void z(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.DivSwitchWrapper) self).initialIcon;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.t5.DivSwitchWrapper) self).activeStartIcon;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o1 = ((api.t5.DivSwitchWrapper) self).nonActiveStartIcon;
                    if (o1 != null) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    o2 = ((api.t5.DivSwitchWrapper) self).iconSetter;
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
}
