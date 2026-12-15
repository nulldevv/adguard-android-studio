package lowered.q4;

/** LabelWrapper.kt (q4.e) */
public final class LabelWrapper {
    /** Lq4/e$a; */
    public static Object m;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/lang/CharSequence; */
    public Object labelText;
    /** Landroid/content/res/ColorStateList; */
    public Object labelTextColor;
    public float labelTextSize;
    public boolean labelTextAllCaps;
    public int labelTextMarginStart;
    public int labelTextMarginTop;
    public int labelTextMarginEnd;
    public int labelTextMarginBottom;
    /** LB6/a; */
    public Object getParentEnabled;
    /** Landroid/widget/TextView; */
    public Object labelTextView;
    /** Ljava/lang/Boolean; */
    public Object labelTextViewCustomEnabled;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q4.LabelWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q4.LabelWrapper$a) o0).$init(o1);
        api.q4.LabelWrapper.m = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;FZIIIILkotlin/jvm/functions/Function1;LB6/a;)V */
    public static void initialize(Object self, Object context, Object labelText, Object labelTextColor, float labelTextSize, int labelTextAllCaps, int labelTextMarginStart, int labelTextMarginTop, int labelTextMarginEnd, int labelTextMarginBottom, Object findTextViewById, Object getParentEnabled) throws Throwable {
        int bits4 = Float.floatToRawIntBits(labelTextSize);
        Object o0 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "findTextViewById";
        api.kotlin.jvm.internal.Intrinsics.f(findTextViewById, o0);
        o0 = "getParentEnabled";
        api.kotlin.jvm.internal.Intrinsics.f(getParentEnabled, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q4.LabelWrapper) self).context = context;
        ((api.q4.LabelWrapper) self).labelText = labelText;
        ((api.q4.LabelWrapper) self).labelTextColor = labelTextColor;
        ((api.q4.LabelWrapper) self).labelTextSize = Float.intBitsToFloat(bits4);
        ((api.q4.LabelWrapper) self).labelTextAllCaps = labelTextAllCaps;
        ((api.q4.LabelWrapper) self).labelTextMarginStart = labelTextMarginStart;
        ((api.q4.LabelWrapper) self).labelTextMarginTop = labelTextMarginTop;
        ((api.q4.LabelWrapper) self).labelTextMarginEnd = labelTextMarginEnd;
        ((api.q4.LabelWrapper) self).labelTextMarginBottom = labelTextMarginBottom;
        ((api.q4.LabelWrapper) self).getParentEnabled = getParentEnabled;
        ((api.q4.LabelWrapper) self).a(findTextViewById);
        return;
    }

    /** a(Lkotlin/jvm/functions/Function1;)V */
    public static void a(Object self, Object findTextViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.C;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findTextViewById = ((api.kotlin.jvm.functions.Function1) findTextViewById).invoke(o0);
                    findTextViewById = bridge.Runtime.cast(findTextViewById, api.android.widget.TextView.class);
                    if (findTextViewById == null) { block = 4; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.q4.LabelWrapper) self).labelTextSize);
                    o2 = ((api.q4.LabelWrapper) self).labelTextColor;
                    i4 = ((api.q4.LabelWrapper) self).labelTextAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findTextViewById;
                    api.T3.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.q4.LabelWrapper) self).labelTextMarginStart;
                    i2 = ((api.q4.LabelWrapper) self).labelTextMarginTop;
                    i3 = ((api.q4.LabelWrapper) self).labelTextMarginEnd;
                    i4 = ((api.q4.LabelWrapper) self).labelTextMarginBottom;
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
                    api.T3.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    o0 = ((api.q4.LabelWrapper) self).labelText;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 8;
                    ((api.android.view.View) findTextViewById).setVisibility(i0);
                    block = 5; continue;
                case 3:
                    ((api.android.widget.TextView) findTextViewById).setText(o0);
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    findTextViewById = null;
                case 5:
                    ((api.q4.LabelWrapper) self).labelTextView = findTextViewById;
                    return;
            }
        }
    }

    /** b(Z)V */
    public static void b(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.LabelWrapper) self).labelTextViewCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.widget.TextView) o0).setEnabled(enabled);
                case 4:
                    return;
            }
        }
    }

    /** c(Ljava/lang/Boolean;)V */
    public static void c(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.q4.LabelWrapper) self).labelTextViewCustomEnabled = enabled;
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.q4.LabelWrapper) self).getParentEnabled;
                    enabled = ((api.B6.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** d(I)V */
    public static void d(Object self, int labelTextId) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.LabelWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getText(labelTextId);
                    ((api.q4.LabelWrapper) self).labelText = oA1;
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(oA1);
                case 3:
                    oA1 = ((api.q4.LabelWrapper) self).labelTextView;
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
    public static void e(Object self, Object labelText) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "labelText";
                    api.kotlin.jvm.internal.Intrinsics.f(labelText, o0);
                    ((api.q4.LabelWrapper) self).labelText = labelText;
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(labelText);
                case 3:
                    labelText = ((api.q4.LabelWrapper) self).labelTextView;
                    if (labelText != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) labelText).setVisibility(i0);
                case 6:
                    return;
            }
        }
    }

    /** f(I)V */
    public static void f(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.LabelWrapper) self).context;
                    oA1 = api.B2.ColorStateListExtensions.a(o0, color);
                    ((api.q4.LabelWrapper) self).labelTextColor = oA1;
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    oA1 = ((api.q4.LabelWrapper) self).labelTextView;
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
    public static void g(Object self, int color) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.LabelWrapper) self).context;
                    oA1 = ((api.android.content.Context) o0).getColorStateList(color);
                    ((api.q4.LabelWrapper) self).labelTextColor = oA1;
                    o0 = ((api.q4.LabelWrapper) self).labelTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setTextColor(oA1);
                case 2:
                    oA1 = ((api.q4.LabelWrapper) self).labelTextView;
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
