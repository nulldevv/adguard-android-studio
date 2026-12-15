package lowered.s5;

/** ButtonWrapper.kt (s5.a) */
public final class ButtonWrapper {
    /** Landroid/content/Context; */
    public Object context;
    public int buttonId;
    /** Ljava/lang/CharSequence; */
    public Object buttonText;
    /** Landroid/content/res/ColorStateList; */
    public Object buttonTextColor;
    public float buttonTextSize;
    public boolean buttonTextAllCaps;
    public int buttonTextMarginStart;
    public int buttonTextMarginTop;
    public int buttonTextMarginEnd;
    public int buttonTextMarginBottom;
    /** Landroid/graphics/drawable/Drawable; */
    public Object buttonBackground;
    public int buttonMinWidth;
    public int buttonMinHeight;
    public int buttonTextPaddingStart;
    public int buttonTextPaddingTop;
    public int buttonTextPaddingEnd;
    public int buttonTextPaddingBottom;
    /** Lt7/a; */
    public Object getParentEnabled;
    /** Landroid/widget/Button; */
    public Object button;
    /** Ljava/lang/Boolean; */
    public Object buttonViewCustomEnabled;

    /** <init>(Landroid/content/Context;ILjava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILandroid/graphics/drawable/Drawable;IIIIIILkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object context, int buttonId, Object buttonText, Object buttonTextColor, float buttonTextSize, int buttonTextAllCaps, int buttonTextMarginStart, int buttonTextMarginTop, int buttonTextMarginEnd, int buttonTextMarginBottom, Object buttonBackground, int buttonMinWidth, int buttonMinHeight, int buttonTextPaddingStart, int buttonTextPaddingTop, int buttonTextPaddingEnd, int buttonTextPaddingBottom, Object findButtonViewById, Object getParentEnabled) throws Throwable {
        int bits5 = Float.floatToRawIntBits(buttonTextSize);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0;
        o0 = self;
        o1 = context;
        o2 = findButtonViewById;
        o3 = getParentEnabled;
        o4 = "context";
        api.kotlin.jvm.internal.Intrinsics.g(context, o4);
        o4 = "findButtonViewById";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o4);
        o4 = "getParentEnabled";
        api.kotlin.jvm.internal.Intrinsics.g(o3, o4);
        ((api.java.lang.Object) self).$init();
        ((api.s5.ButtonWrapper) o0).context = o1;
        i1 = buttonId;
        ((api.s5.ButtonWrapper) o0).buttonId = i1;
        o1 = buttonText;
        ((api.s5.ButtonWrapper) o0).buttonText = o1;
        o1 = buttonTextColor;
        ((api.s5.ButtonWrapper) o0).buttonTextColor = o1;
        i1 = bits5;
        ((api.s5.ButtonWrapper) o0).buttonTextSize = Float.intBitsToFloat(i1);
        i1 = buttonTextAllCaps;
        ((api.s5.ButtonWrapper) o0).buttonTextAllCaps = i1;
        i1 = buttonTextMarginStart;
        ((api.s5.ButtonWrapper) o0).buttonTextMarginStart = i1;
        i1 = buttonTextMarginTop;
        ((api.s5.ButtonWrapper) o0).buttonTextMarginTop = i1;
        i1 = buttonTextMarginEnd;
        ((api.s5.ButtonWrapper) o0).buttonTextMarginEnd = i1;
        i1 = buttonTextMarginBottom;
        ((api.s5.ButtonWrapper) o0).buttonTextMarginBottom = i1;
        o1 = buttonBackground;
        ((api.s5.ButtonWrapper) o0).buttonBackground = o1;
        i1 = buttonMinWidth;
        ((api.s5.ButtonWrapper) o0).buttonMinWidth = i1;
        i1 = buttonMinHeight;
        ((api.s5.ButtonWrapper) o0).buttonMinHeight = i1;
        i1 = buttonTextPaddingStart;
        ((api.s5.ButtonWrapper) o0).buttonTextPaddingStart = i1;
        i1 = buttonTextPaddingTop;
        ((api.s5.ButtonWrapper) o0).buttonTextPaddingTop = i1;
        i1 = buttonTextPaddingEnd;
        ((api.s5.ButtonWrapper) o0).buttonTextPaddingEnd = i1;
        i1 = buttonTextPaddingBottom;
        ((api.s5.ButtonWrapper) o0).buttonTextPaddingBottom = i1;
        ((api.s5.ButtonWrapper) o0).getParentEnabled = o3;
        ((api.s5.ButtonWrapper) self).a(o2);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object findButtonViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.s5.ButtonWrapper) self).buttonId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findButtonViewById = ((api.kotlin.jvm.functions.Function1) findButtonViewById).invoke(o0);
                    findButtonViewById = bridge.Runtime.cast(findButtonViewById, api.android.widget.Button.class);
                    if (findButtonViewById == null) { block = 4; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.s5.ButtonWrapper) self).buttonTextSize);
                    o2 = ((api.s5.ButtonWrapper) self).buttonTextColor;
                    i4 = ((api.s5.ButtonWrapper) self).buttonTextAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findButtonViewById;
                    api.W4.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.s5.ButtonWrapper) self).buttonTextMarginStart;
                    i2 = ((api.s5.ButtonWrapper) self).buttonTextMarginTop;
                    i3 = ((api.s5.ButtonWrapper) self).buttonTextMarginEnd;
                    i4 = ((api.s5.ButtonWrapper) self).buttonTextMarginBottom;
                    i5 = ((api.s5.ButtonWrapper) self).buttonTextPaddingStart;
                    i6 = ((api.s5.ButtonWrapper) self).buttonTextPaddingTop;
                    i7 = ((api.s5.ButtonWrapper) self).buttonTextPaddingEnd;
                    i8 = ((api.s5.ButtonWrapper) self).buttonTextPaddingBottom;
                    api.W4.ApplyConfigExtensions.d(o0, i1, i2, i3, i4, i5, i6, i7, i8);
                    o0 = ((api.s5.ButtonWrapper) self).buttonBackground;
                    ((api.android.view.View) findButtonViewById).setBackground(o0);
                    o0 = ((api.android.view.View) findButtonViewById).getContext();
                    o1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i2 = ((api.s5.ButtonWrapper) self).buttonMinWidth;
                    i3 = ((api.android.widget.TextView) findButtonViewById).getMinWidth();
                    i0 = api.y3.DimensionExtensions.c(o0, i2, i3);
                    ((api.android.widget.TextView) findButtonViewById).setMinWidth(i0);
                    o0 = ((api.android.view.View) findButtonViewById).getContext();
                    api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
                    i1 = ((api.s5.ButtonWrapper) self).buttonMinHeight;
                    i2 = ((api.android.widget.TextView) findButtonViewById).getMinHeight();
                    i0 = api.y3.DimensionExtensions.c(o0, i1, i2);
                    ((api.android.widget.TextView) findButtonViewById).setMinHeight(i0);
                    o0 = ((api.s5.ButtonWrapper) self).buttonText;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 8;
                    ((api.android.view.View) findButtonViewById).setVisibility(i0);
                    block = 5; continue;
                case 3:
                    ((api.android.widget.TextView) findButtonViewById).setText(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    findButtonViewById = null;
                case 5:
                    ((api.s5.ButtonWrapper) self).button = findButtonViewById;
                    return;
            }
        }
    }

    /** b(I)V */
    public static void b(Object self, int backgroundRes) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setBackgroundResource(backgroundRes);
                case 2:
                    return;
            }
        }
    }

    /** c(Landroid/view/View$OnClickListener;)V */
    public static void c(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.view.View) o0).setOnClickListener(listener);
                case 2:
                    return;
            }
        }
    }

    /** d()V */
    public static void d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i1 = 1;
                    ((api.android.view.View) o0).setFocusable(i1);
                case 3:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                    ((api.android.view.View) o0).setFocusableInTouchMode(i1);
                case 6:
                    return;
            }
        }
    }

    /** e(I)V */
    public static void e(Object self, int minHeight) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.s5.ButtonWrapper) self).context;
                    i2 = 0;
                    o2 = null;
                    minHeight = api.y3.DimensionExtensions.c(o1, minHeight, i2);
                    ((api.android.widget.TextView) o0).setMinHeight(minHeight);
                case 3:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int minWidth) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.s5.ButtonWrapper) self).context;
                    i2 = 0;
                    o2 = null;
                    minWidth = api.y3.DimensionExtensions.c(o1, minWidth, i2);
                    ((api.android.widget.TextView) o0).setMinWidth(minWidth);
                case 3:
                    return;
            }
        }
    }

    /** g(I)V */
    public static void g(Object self, int textId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(textId);
                case 2:
                    oA1 = ((api.s5.ButtonWrapper) self).button;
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

    /** h(Ljava/lang/CharSequence;)V */
    public static void h(Object self, Object text) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.g(text, o0);
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(text);
                case 3:
                    text = ((api.s5.ButtonWrapper) self).button;
                    if (text != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) text).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** i(Z)V */
    public static void i(Object self, int allCaps) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setAllCaps(allCaps);
                case 3:
                    return;
            }
        }
    }

    /** j(I)V */
    public static void j(Object self, int colorRes) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(colorRes);
                    ((api.s5.ButtonWrapper) self).buttonTextColor = oA1;
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** k(I)V */
    public static void k(Object self, int colorAttr) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).context;
                    oA1 = api.y3.ColorStateListExtensions.a(o0, colorAttr);
                    ((api.s5.ButtonWrapper) self).buttonTextColor = oA1;
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    return;
            }
        }
    }

    /** l(I)V */
    public static void l(Object self, int visibility) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.view.View) o0).setVisibility(visibility);
                case 3:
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
                    ((api.s5.ButtonWrapper) self).buttonViewCustomEnabled = enabled;
                    o0 = ((api.s5.ButtonWrapper) self).button;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.s5.ButtonWrapper) self).getParentEnabled;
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
}
