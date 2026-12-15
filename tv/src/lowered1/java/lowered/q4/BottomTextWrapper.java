package lowered.q4;

/** BottomTextWrapper.kt (q4.b) */
public final class BottomTextWrapper {
    /** Lq4/b$b; */
    public static Object q;
    /** Landroid/content/Context; */
    public Object context;
    /** Landroid/content/res/ColorStateList; */
    public Object bottomTextColor;
    /** Landroid/content/res/ColorStateList; */
    public Object mistakeTextColor;
    public float bottomTextSize;
    public int bottomTextMarginTop;
    public int bottomTextMarginStart;
    public int bottomTextMarginEnd;
    public boolean bottomTextAllCaps;
    /** Lkotlin/jvm/functions/Function2; */
    public Object onBottomTextTypeChanged;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onBottomTextConfigured;
    /** LB6/a; */
    public Object getParentEnabled;
    /** Landroid/widget/TextView; */
    public Object bottomTextView;
    /** Ljava/lang/Boolean; */
    public Object bottomTextCustomEnabled;
    public int currentBottomTextType;
    public int currentHideStrategy;
    /** Ljava/util/HashMap; */
    public Object bottomTextStrings;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.q4.BottomTextWrapper$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.q4.BottomTextWrapper$b) o0).$init(o1);
        api.q4.BottomTextWrapper.q = o0;
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FIIIZIILkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LB6/a;Ljava/lang/CharSequence;Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object context, Object bottomTextColor, Object mistakeTextColor, float bottomTextSize, int bottomTextMarginTop, int bottomTextMarginStart, int bottomTextMarginEnd, int bottomTextAllCaps, int initialBottomTextType, int initialHideStrategy, Object onBottomTextTypeChanged, Object onBottomTextConfigured, Object findTextViewById, Object getParentEnabled, Object regularText, Object mistakeText) throws Throwable {
        int bits4 = Float.floatToRawIntBits(bottomTextSize);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = context;
                    o2 = onBottomTextTypeChanged;
                    o3 = onBottomTextConfigured;
                    o4 = findTextViewById;
                    o5 = getParentEnabled;
                    o6 = regularText;
                    o7 = mistakeText;
                    o8 = "context";
                    api.kotlin.jvm.internal.Intrinsics.f(context, o8);
                    o8 = "onBottomTextTypeChanged";
                    api.kotlin.jvm.internal.Intrinsics.f(o2, o8);
                    o8 = "onBottomTextConfigured";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, o8);
                    o8 = "findTextViewById";
                    api.kotlin.jvm.internal.Intrinsics.f(o4, o8);
                    o8 = "getParentEnabled";
                    api.kotlin.jvm.internal.Intrinsics.f(o5, o8);
                    ((api.java.lang.Object) self).$init();
                    ((api.q4.BottomTextWrapper) o0).context = o1;
                    o1 = bottomTextColor;
                    ((api.q4.BottomTextWrapper) o0).bottomTextColor = o1;
                    o1 = mistakeTextColor;
                    ((api.q4.BottomTextWrapper) o0).mistakeTextColor = o1;
                    i1 = bits4;
                    ((api.q4.BottomTextWrapper) o0).bottomTextSize = Float.intBitsToFloat(i1);
                    i1 = bottomTextMarginTop;
                    ((api.q4.BottomTextWrapper) o0).bottomTextMarginTop = i1;
                    i1 = bottomTextMarginStart;
                    ((api.q4.BottomTextWrapper) o0).bottomTextMarginStart = i1;
                    i1 = bottomTextMarginEnd;
                    ((api.q4.BottomTextWrapper) o0).bottomTextMarginEnd = i1;
                    i1 = bottomTextAllCaps;
                    ((api.q4.BottomTextWrapper) o0).bottomTextAllCaps = i1;
                    ((api.q4.BottomTextWrapper) o0).onBottomTextTypeChanged = o2;
                    ((api.q4.BottomTextWrapper) o0).onBottomTextConfigured = o3;
                    ((api.q4.BottomTextWrapper) o0).getParentEnabled = o5;
                    i1 = initialBottomTextType;
                    ((api.q4.BottomTextWrapper) o0).currentBottomTextType = i1;
                    i1 = initialHideStrategy;
                    ((api.q4.BottomTextWrapper) o0).currentHideStrategy = i1;
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    ((api.q4.BottomTextWrapper) o0).bottomTextStrings = o1;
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
                    ((api.q4.BottomTextWrapper) self).g(o4);
                    return;
            }
        }
    }

    /** a(Lq4/b;)Ljava/util/HashMap; */
    public static Object a(Object arg1) throws Throwable {
        arg1 = ((api.q4.BottomTextWrapper) arg1).bottomTextStrings;
        return arg1;
    }

    /** b(Lq4/b;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.q4.BottomTextWrapper) arg1).currentBottomTextType;
        return iA0;
    }

    /** c(Lq4/b;)I */
    public static int c(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.q4.BottomTextWrapper) arg1).currentHideStrategy;
        return iA0;
    }

    /** d(I)V */
    public static void d(Object self, int visibility) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    o0 = ((api.q4.BottomTextWrapper) self).e(o0);
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setVisibility(visibility);
                case 4:
                    return;
                case 5:
                    o1 = api.android.transition.TransitionSet.$allocate();
                    ((api.android.transition.TransitionSet) o1).$init();
                    i2 = 1;
                    ((api.android.transition.TransitionSet) o1).setOrdering(i2);
                    api.android.transition.TransitionManager.beginDelayedTransition(o0, o1);
                    o1 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    ((api.android.view.View) o1).setVisibility(visibility);
                case 8:
                    ((api.android.view.View) o0).requestLayout();
                    return;
            }
        }
    }

    /** e(Landroid/view/View;)Landroid/view/ViewGroup; */
    public static Object e(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (view != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    view = ((api.android.view.View) view).getParent();
                case 3:
                    if (view == null) { block = 6; continue; }
                case 4:
                    i1 = (view instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    view = ((api.android.view.ViewParent) view).getParent();
                    block = 3; continue;
                case 6:
                    i1 = (view instanceof api.android.view.ViewGroup ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o0 = view;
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
                    i0 = ((api.q4.BottomTextWrapper) self).currentBottomTextType;
                    i1 = 0;
                    o1 = null;
                    ((api.q4.BottomTextWrapper) self).currentBottomTextType = i1;
                    o2 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o2 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i3 = 0;
                    o3 = null;
                    ((api.android.widget.TextView) o2).setText(o3);
                case 3:
                    i2 = 8;
                    ((api.q4.BottomTextWrapper) self).d(i2);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o2 = ((api.q4.BottomTextWrapper) self).onBottomTextTypeChanged;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    ((api.kotlin.jvm.functions.Function2) o2).invoke(o0, o1);
                case 5:
                    return;
            }
        }
    }

    /** g(Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object findTextViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.l2.e.c;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findTextViewById = ((api.kotlin.jvm.functions.Function1) findTextViewById).invoke(o0);
                    findTextViewById = bridge.Runtime.cast(findTextViewById, api.android.widget.TextView.class);
                    if (findTextViewById == null) { block = 5; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.q4.BottomTextWrapper) self).bottomTextSize);
                    i0 = ((api.q4.BottomTextWrapper) self).currentBottomTextType;
                    i1 = 1;
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.q4.BottomTextWrapper) self).mistakeTextColor;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextColor;
                case 4:
                    o2 = o0;
                    i4 = ((api.q4.BottomTextWrapper) self).bottomTextAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findTextViewById;
                    api.T3.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.q4.BottomTextWrapper) self).bottomTextMarginStart;
                    i3 = ((api.q4.BottomTextWrapper) self).bottomTextMarginEnd;
                    i2 = ((api.q4.BottomTextWrapper) self).bottomTextMarginTop;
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
                    api.T3.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    i0 = 8;
                    ((api.android.view.View) findTextViewById).setVisibility(i0);
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    findTextViewById = null;
                case 6:
                    ((api.q4.BottomTextWrapper) self).bottomTextView = findTextViewById;
                    findTextViewById = ((api.q4.BottomTextWrapper) self).onBottomTextConfigured;
                    o0 = api.q4.BottomTextWrapper$a.$allocate();
                    ((api.q4.BottomTextWrapper$a) o0).$init(self);
                    ((api.kotlin.jvm.functions.Function1) findTextViewById).invoke(o0);
                    return;
            }
        }
    }

    /** h(Ljava/lang/Boolean;)V */
    public static void h(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.q4.BottomTextWrapper) self).bottomTextCustomEnabled = enabled;
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.q4.BottomTextWrapper) self).getParentEnabled;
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

    /** i(Z)V */
    public static void i(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.q4.BottomTextWrapper) self).bottomTextView;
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

    /** j(I)V */
    public static void j(Object self, int strategy) throws Throwable {
        ((api.q4.BottomTextWrapper) self).currentHideStrategy = strategy;
        return;
    }

    /** k(II)V */
    public static void k(Object self, int textId, int type) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.q4.BottomTextWrapper) self).context;
        oA1 = ((api.android.content.Context) o0).getText(textId);
        o0 = "getText(...)";
        api.kotlin.jvm.internal.Intrinsics.e(oA1, o0);
        ((api.q4.BottomTextWrapper) self).l(oA1, type);
        return;
    }

    /** l(Ljava/lang/CharSequence;I)V */
    public static void l(Object self, Object text, int type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i1 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.f(text, o0);
                    i0 = ((api.q4.BottomTextWrapper) self).currentBottomTextType;
                    o1 = api.java.lang.Integer.valueOf(type);
                    o2 = ((api.q4.BottomTextWrapper) self).bottomTextStrings;
                    ((api.java.util.Map) o2).put(o1, text);
                    ((api.q4.BottomTextWrapper) self).currentBottomTextType = type;
                    i1 = 1;
                    if (type != i1) { block = 3; continue; }
                case 1:
                    o1 = ((api.q4.BottomTextWrapper) self).mistakeTextColor;
                    if (o1 != null) { block = 4; continue; }
                case 2:
                    o1 = ((api.q4.BottomTextWrapper) self).bottomTextColor;
                    block = 4; continue;
                case 3:
                    o1 = ((api.q4.BottomTextWrapper) self).bottomTextColor;
                case 4:
                    o2 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    i3 = 8;
                    ((api.android.view.View) o2).setVisibility(i3);
                case 7:
                    o2 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o2 == null) { block = 9; continue; }
                case 8:
                    ((api.android.widget.TextView) o2).setTextColor(o1);
                case 9:
                    o1 = ((api.q4.BottomTextWrapper) self).bottomTextView;
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    ((api.android.widget.TextView) o1).setText(text);
                case 12:
                    iA1 = 0;
                    text = null;
                    ((api.q4.BottomTextWrapper) self).d(iA1);
                    text = ((api.q4.BottomTextWrapper) self).onBottomTextTypeChanged;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    oA2 = api.java.lang.Integer.valueOf(type);
                    ((api.kotlin.jvm.functions.Function2) text).invoke(o0, oA2);
                    return;
            }
        }
    }
}
