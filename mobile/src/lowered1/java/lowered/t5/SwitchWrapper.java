package lowered.t5;

/** SwitchWrapper.kt (t5.o) */
public abstract class SwitchWrapper {
    public boolean checked;
    public String switchTalkback;
    public int switchMarginStart;
    public int switchMarginTop;
    public int switchMarginEnd;
    public int switchMarginBottom;
    public int switchVerticalGravity;
    /** Lt7/a; */
    public Object getParentEnabled;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onCheckedChangeListener;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch; */
    public Object switchView;
    /** Ljava/lang/Boolean; */
    public Object switchViewCustomEnabled;
    public int thumbTintAttrId;
    public int trackTintAttrId;

    /** i(Lcom/adguard/mobile/multikit/common/ui/view/ConstructSwitch;)V */
    public abstract void i(Object arg1);

    /** <init>(ZLjava/lang/String;IIIIILkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int checked, Object switchTalkback, int switchMarginStart, int switchMarginTop, int switchMarginEnd, int switchMarginBottom, int switchVerticalGravity, Object findSwitchById, Object getParentEnabled) throws Throwable {
        Object o0 = null;
        o0 = "findSwitchById";
        api.kotlin.jvm.internal.Intrinsics.g(findSwitchById, o0);
        o0 = "getParentEnabled";
        api.kotlin.jvm.internal.Intrinsics.g(getParentEnabled, o0);
        ((api.java.lang.Object) self).$init();
        ((api.t5.SwitchWrapper) self).checked = checked;
        ((api.t5.SwitchWrapper) self).switchTalkback = switchTalkback;
        ((api.t5.SwitchWrapper) self).switchMarginStart = switchMarginStart;
        ((api.t5.SwitchWrapper) self).switchMarginTop = switchMarginTop;
        ((api.t5.SwitchWrapper) self).switchMarginEnd = switchMarginEnd;
        ((api.t5.SwitchWrapper) self).switchMarginBottom = switchMarginBottom;
        ((api.t5.SwitchWrapper) self).switchVerticalGravity = switchVerticalGravity;
        ((api.t5.SwitchWrapper) self).getParentEnabled = getParentEnabled;
        checked = api.i3.b.p1;
        ((api.t5.SwitchWrapper) self).thumbTintAttrId = checked;
        checked = api.i3.b.q1;
        ((api.t5.SwitchWrapper) self).trackTintAttrId = checked;
        ((api.t5.SwitchWrapper) self).e(findSwitchById);
        return;
    }

    /** a(Landroid/content/Context;)Landroid/graphics/drawable/Drawable; */
    public static Object a(Object self, Object context) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.i3.e.e;
        o0 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(context, i0);
        i1 = api.i3.e.f;
        context = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(context, i1);
        o1 = api.android.graphics.drawable.StateListDrawable.$allocate();
        ((api.android.graphics.drawable.StateListDrawable) o1).$init();
        i2 = -16842912;
        i3 = -16842919;
        o2 = new int[] {i2, i3};
        ((api.android.graphics.drawable.StateListDrawable) o1).addState(o2, o0);
        i0 = 0x10100a0;
        o0 = new int[] {i0, i3};
        ((api.android.graphics.drawable.StateListDrawable) o1).addState(o0, context);
        return o1;
    }

    /** b(ZZ)V */
    public static void b(Object self, int gainFocus, int isParentEnabled) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchViewCustomEnabled;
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
                    o2 = new int[] {i3, i4, i2};
                    if (isParentEnabled == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                case 7:
                    isParentEnabled = -16842912;
                    oA2 = new int[] {i3, isParentEnabled, i0};
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 16; continue; }
                case 8:
                    if (gainFocus == 0) { block = 15; continue; }
                case 9:
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) o0).getThumbTintList();
                    i1 = 0;
                    o1 = null;
                    if (oA1 == null) { block = 11; continue; }
                case 10:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    oA1 = api.com.adguard.mobile.multikit.common.ui.extension.StateListExtensions.a(oA1, o2, oA2);
                    block = 12; continue;
                case 11:
                    oA1 = o1;
                case 12:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setThumbTintList(oA1);
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) o0).getTrackTintList();
                    if (oA1 == null) { block = 14; continue; }
                case 13:
                    api.kotlin.jvm.internal.Intrinsics.d(oA1);
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.StateListExtensions.a(oA1, o2, oA2);
                case 14:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setTrackTintList(o1);
                    block = 16; continue;
                case 15:
                    gainFocus = ((api.t5.SwitchWrapper) self).trackTintAttrId;
                    ((api.t5.SwitchWrapper) self).setTrackTintListColorByAttribute(gainFocus);
                    gainFocus = ((api.t5.SwitchWrapper) self).thumbTintAttrId;
                    ((api.t5.SwitchWrapper) self).setThumbTintListColorByAttribute(gainFocus);
                case 16:
                    return;
            }
        }
    }

    /** c()Lkotlin/jvm/functions/Function1; */
    public static Object getOnCheckedChangeListener(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t5.SwitchWrapper) self).onCheckedChangeListener;
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object getSwitchTalkback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.t5.SwitchWrapper) self).switchTalkback;
        return o0;
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object findSwitchById) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.a0;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findSwitchById = ((api.kotlin.jvm.functions.Function1) findSwitchById).invoke(o0);
                    findSwitchById = bridge.Runtime.cast(findSwitchById, api.com.adguard.mobile.multikit.common.ui.view.ConstructSwitch.class);
                    if (findSwitchById == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.t5.SwitchWrapper) self).checked;
                    ((api.androidx.appcompat.widget.SwitchCompat) findSwitchById).setChecked(i0);
                    i0 = ((api.android.view.View) findSwitchById).getId();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.android.view.View) findSwitchById).setTag(o0);
                    i1 = ((api.t5.SwitchWrapper) self).switchVerticalGravity;
                    i2 = ((api.t5.SwitchWrapper) self).switchMarginStart;
                    i4 = ((api.t5.SwitchWrapper) self).switchMarginTop;
                    i3 = ((api.t5.SwitchWrapper) self).switchMarginEnd;
                    i5 = ((api.t5.SwitchWrapper) self).switchMarginBottom;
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
                    o0 = findSwitchById;
                    api.r5.Extensions.b(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, i10, o11);
                    o0 = ((api.android.view.View) findSwitchById).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    o0 = ((api.t5.SwitchWrapper) self).a(o0);
                    ((api.androidx.appcompat.widget.SwitchCompat) findSwitchById).setThumbDrawable(o0);
                    o0 = ((api.t5.SwitchWrapper) self).switchTalkback;
                    ((api.android.view.View) findSwitchById).setContentDescription(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) findSwitchById).setClickable(i0);
                    ((api.android.view.View) findSwitchById).setLongClickable(i0);
                    ((api.t5.SwitchWrapper) self).f(findSwitchById);
                    ((api.t5.SwitchWrapper) self).i(findSwitchById);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    findSwitchById = null;
                case 3:
                    ((api.t5.SwitchWrapper) self).switchView = findSwitchById;
                    return;
            }
        }
    }

    /** f(Landroid/view/View;)V */
    public static void f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.t5.SwitchWrapper$a.$allocate();
        ((api.t5.SwitchWrapper$a) o0).$init();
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
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.android.view.View) o0).callOnClick();
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).toggle();
                case 5:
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
                    o0 = ((api.t5.SwitchWrapper) self).switchViewCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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
    public static void j(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(listener);
                case 2:
                    listener = ((api.t5.SwitchWrapper) self).switchView;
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

    /** k(Ljava/lang/Boolean;)V */
    public static void k(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.t5.SwitchWrapper) self).switchViewCustomEnabled = enabled;
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.t5.SwitchWrapper) self).getParentEnabled;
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

    /** l(ZLkotlin/jvm/functions/Function1;)V */
    public static void l(Object self, int checked, Object onCheckChanged) throws Throwable {
        Object o0 = null;
        o0 = "onCheckChanged";
        api.kotlin.jvm.internal.Intrinsics.g(onCheckChanged, o0);
        ((api.t5.SwitchWrapper) self).setCheckedQuietly(checked);
        ((api.t5.SwitchWrapper) self).setOnSwitchCheckedChangeListener(onCheckChanged);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int checked) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setChecked(checked);
                case 3:
                    return;
            }
        }
    }

    /** setCheckedQuietly(Z)V */
    public static void setCheckedQuietly(Object self, int checked) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.widget.CompoundButton) o0).setOnCheckedChangeListener(o1);
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).setChecked(checked);
                    ((api.t5.SwitchWrapper) self).i(o0);
                case 2:
                    return;
            }
        }
    }

    /** setOnSwitchCheckedChangeListener(Lkotlin/jvm/functions/Function1;)V */
    public static void setOnSwitchCheckedChangeListener(Object self, Object listener) throws Throwable {
        ((api.t5.SwitchWrapper) self).onCheckedChangeListener = listener;
        return;
    }

    /** setSwitchTalkback(I)V */
    public static void setSwitchTalkback(Object self, int resId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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

    /** setThumbTintListColorByAttribute(I)V */
    public static void setThumbTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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
                    ((api.t5.SwitchWrapper) self).thumbTintAttrId = attrId;
                    o1 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    attrId = api.y3.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setThumbTintList(oA1);
                    block = 12; continue;
                case 9:
                    attrId = api.i3.b.p1;
                    ((api.t5.SwitchWrapper) self).thumbTintAttrId = attrId;
                    o1 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    attrId = api.y3.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setThumbTintList(oA1);
                case 12:
                    return;
            }
        }
    }

    /** setTrackTintListColorByAttribute(I)V */
    public static void setTrackTintListColorByAttribute(Object self, int attrId) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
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
                    ((api.t5.SwitchWrapper) self).trackTintAttrId = attrId;
                    o1 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    attrId = api.y3.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
                    ((api.androidx.appcompat.widget.SwitchCompat) o1).setTrackTintList(oA1);
                    block = 12; continue;
                case 9:
                    attrId = api.i3.b.q1;
                    ((api.t5.SwitchWrapper) self).trackTintAttrId = attrId;
                    o1 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    attrId = api.y3.ResourceExtensions.a(o0, attrId);
                    oA1 = ((api.android.content.Context) o0).getColorStateList(attrId);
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
                    o0 = ((api.t5.SwitchWrapper) self).switchView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) o0).toggle();
                case 2:
                    return;
            }
        }
    }
}
