package lowered.H2;

/** TextBlockWrapper.kt (H2.l) */
public final class TextBlockWrapper {
    public int titleId;
    public int summaryId;
    /** Landroid/content/res/ColorStateList; */
    public Object titleColor;
    /** Landroid/content/res/ColorStateList; */
    public Object summaryColor;
    public float titleTextSize;
    public float summaryTextSize;
    public int summaryMarginTop;
    public boolean titleAllCaps;
    public boolean summaryAllCaps;
    /** Ljava/lang/CharSequence; */
    public Object titleText;
    /** Ljava/lang/CharSequence; */
    public Object summaryText;
    /** Landroid/content/res/ColorStateList; */
    public Object unselectedTitleTextColor;
    /** Landroid/content/res/ColorStateList; */
    public Object unselectedSummaryTextColor;
    /** Lt7/a; */
    public Object getParentEnabled;
    /** Landroid/widget/TextView; */
    public Object titleTextView;
    /** Landroid/widget/TextView; */
    public Object summaryTextView;
    /** Ljava/lang/Boolean; */
    public Object titleViewCustomEnabled;
    /** Ljava/lang/Boolean; */
    public Object summaryViewCustomEnabled;
    /** Ljava/lang/Boolean; */
    public Object selected;

    /** <init>(IILandroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, int titleId, int summaryId, Object titleColor, Object summaryColor, float titleTextSize, float summaryTextSize, int summaryMarginTop, int titleAllCaps, int summaryAllCaps, Object titleText, Object summaryText, Object unselectedTitleTextColor, Object unselectedSummaryTextColor, Object findTextViewById, Object getParentEnabled) throws Throwable {
        int bits5 = Float.floatToRawIntBits(titleTextSize);
        int bits6 = Float.floatToRawIntBits(summaryTextSize);
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = self;
        o1 = findTextViewById;
        o2 = getParentEnabled;
        o3 = "findTextViewById";
        api.kotlin.jvm.internal.Intrinsics.g(o1, o3);
        o3 = "getParentEnabled";
        api.kotlin.jvm.internal.Intrinsics.g(o2, o3);
        ((api.java.lang.Object) self).$init();
        i3 = titleId;
        ((api.H2.TextBlockWrapper) o0).titleId = i3;
        i3 = summaryId;
        ((api.H2.TextBlockWrapper) o0).summaryId = i3;
        o3 = titleColor;
        ((api.H2.TextBlockWrapper) o0).titleColor = o3;
        o3 = summaryColor;
        ((api.H2.TextBlockWrapper) o0).summaryColor = o3;
        i3 = bits5;
        ((api.H2.TextBlockWrapper) o0).titleTextSize = Float.intBitsToFloat(i3);
        i3 = bits6;
        ((api.H2.TextBlockWrapper) o0).summaryTextSize = Float.intBitsToFloat(i3);
        i3 = summaryMarginTop;
        ((api.H2.TextBlockWrapper) o0).summaryMarginTop = i3;
        i3 = titleAllCaps;
        ((api.H2.TextBlockWrapper) o0).titleAllCaps = i3;
        i3 = summaryAllCaps;
        ((api.H2.TextBlockWrapper) o0).summaryAllCaps = i3;
        o3 = titleText;
        ((api.H2.TextBlockWrapper) o0).titleText = o3;
        o3 = summaryText;
        ((api.H2.TextBlockWrapper) o0).summaryText = o3;
        o3 = unselectedTitleTextColor;
        ((api.H2.TextBlockWrapper) o0).unselectedTitleTextColor = o3;
        o3 = unselectedSummaryTextColor;
        ((api.H2.TextBlockWrapper) o0).unselectedSummaryTextColor = o3;
        ((api.H2.TextBlockWrapper) o0).getParentEnabled = o2;
        ((api.H2.TextBlockWrapper) self).e(o1);
        ((api.H2.TextBlockWrapper) self).d(o1);
        return;
    }

    /** a(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.H2.TextBlockWrapper.h(arg1, arg2, arg3);
        return;
    }

    /** b(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.H2.TextBlockWrapper.g(arg1, arg2, arg3);
        return;
    }

    /** g(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void g(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$listener";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        ((api.H2.TextBlockWrapper) arg1).c(arg2);
        return;
    }

    /** h(LH2/l;Lkotlin/jvm/functions/Function1;Landroid/view/View;)V */
    public static void h(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg3 = "this$0";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg3);
        arg3 = "$listener";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, arg3);
        ((api.H2.TextBlockWrapper) arg1).c(arg2);
        return;
    }

    /** c(Lkotlin/jvm/functions/Function1;)V */
    public static void c(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.H2.TextBlockWrapper) self).selected;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.lang.Boolean.FALSE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    o0 = ((api.H2.TextBlockWrapper) self).selected;
                    o2 = api.java.lang.Boolean.TRUE;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o2);
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.H2.TextBlockWrapper) self).selected = o0;
                    ((api.kotlin.jvm.functions.Function1) listener).invoke(o1);
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.H2.TextBlockWrapper) self).selected = o0;
                    ((api.kotlin.jvm.functions.Function1) listener).invoke(o0);
                case 6:
                    return;
            }
        }
    }

    /** d(Lkotlin/jvm/functions/Function1;)V */
    public static void d(Object self, Object findTextViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H2.TextBlockWrapper) self).summaryId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findTextViewById = ((api.kotlin.jvm.functions.Function1) findTextViewById).invoke(o0);
                    findTextViewById = bridge.Runtime.cast(findTextViewById, api.android.widget.TextView.class);
                    if (findTextViewById == null) { block = 2; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.H2.TextBlockWrapper) self).summaryTextSize);
                    o2 = ((api.H2.TextBlockWrapper) self).summaryColor;
                    i4 = ((api.H2.TextBlockWrapper) self).summaryAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findTextViewById;
                    api.W4.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i2 = ((api.H2.TextBlockWrapper) self).summaryMarginTop;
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
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    findTextViewById = null;
                case 3:
                    ((api.H2.TextBlockWrapper) self).summaryTextView = findTextViewById;
                    findTextViewById = ((api.H2.TextBlockWrapper) self).summaryText;
                    if (findTextViewById == null) { block = 5; continue; }
                case 4:
                    ((api.H2.TextBlockWrapper) self).i(findTextViewById);
                case 5:
                    return;
            }
        }
    }

    /** e(Lkotlin/jvm/functions/Function1;)V */
    public static void e(Object self, Object findTextViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.H2.TextBlockWrapper) self).titleId;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findTextViewById = ((api.kotlin.jvm.functions.Function1) findTextViewById).invoke(o0);
                    findTextViewById = bridge.Runtime.cast(findTextViewById, api.android.widget.TextView.class);
                    if (findTextViewById == null) { block = 2; continue; }
                case 1:
                    i3 = Float.floatToRawIntBits(((api.H2.TextBlockWrapper) self).titleTextSize);
                    o2 = ((api.H2.TextBlockWrapper) self).titleColor;
                    i4 = ((api.H2.TextBlockWrapper) self).titleAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findTextViewById;
                    api.W4.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    findTextViewById = null;
                case 3:
                    ((api.H2.TextBlockWrapper) self).titleTextView = findTextViewById;
                    findTextViewById = ((api.H2.TextBlockWrapper) self).titleText;
                    if (findTextViewById == null) { block = 5; continue; }
                case 4:
                    ((api.H2.TextBlockWrapper) self).k(findTextViewById);
                case 5:
                    return;
            }
        }
    }

    /** f(Lkotlin/jvm/functions/Function1;)V */
    public static void f(Object self, Object listener) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.H2.TextBlockWrapper) self).titleTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.H2.j.$allocate();
                    ((api.H2.j) o1).$init(self, listener);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 2:
                    o0 = ((api.H2.TextBlockWrapper) self).summaryTextView;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = api.H2.k.$allocate();
                    ((api.H2.k) o1).$init(self, listener);
                    ((api.android.view.View) o0).setOnClickListener(o1);
                case 4:
                    return;
            }
        }
    }

    /** i(Ljava/lang/CharSequence;)V */
    public static void i(Object self, Object summaryText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "summaryText";
                    api.kotlin.jvm.internal.Intrinsics.g(summaryText, o0);
                    o0 = ((api.H2.TextBlockWrapper) self).summaryTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(summaryText);
                case 3:
                    return;
            }
        }
    }

    /** j(Ljava/lang/Boolean;)V */
    public static void j(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.H2.TextBlockWrapper) self).summaryViewCustomEnabled = enabled;
                    o0 = ((api.H2.TextBlockWrapper) self).summaryTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.H2.TextBlockWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** k(Ljava/lang/CharSequence;)V */
    public static void k(Object self, Object titleText) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "titleText";
                    api.kotlin.jvm.internal.Intrinsics.g(titleText, o0);
                    o0 = ((api.H2.TextBlockWrapper) self).titleTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setText(titleText);
                case 3:
                    return;
            }
        }
    }

    /** l(Ljava/lang/Boolean;)V */
    public static void l(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.H2.TextBlockWrapper) self).titleViewCustomEnabled = enabled;
                    o0 = ((api.H2.TextBlockWrapper) self).titleTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.H2.TextBlockWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.widget.TextView) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** m(Ljava/lang/Boolean;)V */
    public static void m(Object self, Object selected) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = selected;
                    ((api.H2.TextBlockWrapper) o0).selected = o1;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o2 = api.java.lang.Boolean.TRUE;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 3:
                    o3 = ((api.H2.TextBlockWrapper) o0).titleTextView;
                    if (o3 == null) { block = 5; continue; }
                case 4:
                    o5 = ((api.H2.TextBlockWrapper) o0).titleColor;
                    i8 = 13;
                    i9 = 0;
                    o9 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    api.W4.FontStyleExtensions.b(o3, i4, o5, Float.intBitsToFloat(i6), i7, i8, o9);
                case 5:
                    o10 = ((api.H2.TextBlockWrapper) o0).summaryTextView;
                    if (o10 == null) { block = 12; continue; }
                case 6:
                    o12 = ((api.H2.TextBlockWrapper) o0).summaryColor;
                    i15 = 13;
                    i16 = 0;
                    o16 = null;
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    api.W4.FontStyleExtensions.b(o10, i11, o12, Float.intBitsToFloat(i13), i14, i15, o16);
                    block = 12; continue;
                case 7:
                    o2 = api.java.lang.Boolean.FALSE;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    o2 = ((api.H2.TextBlockWrapper) o0).titleTextView;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    o4 = ((api.H2.TextBlockWrapper) o0).unselectedTitleTextColor;
                    i7 = 13;
                    i8 = 0;
                    o8 = null;
                    i3 = 0;
                    o3 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.W4.FontStyleExtensions.b(o2, i3, o4, Float.intBitsToFloat(i5), i6, i7, o8);
                case 10:
                    o9 = ((api.H2.TextBlockWrapper) o0).summaryTextView;
                    if (o9 == null) { block = 12; continue; }
                case 11:
                    o11 = ((api.H2.TextBlockWrapper) o0).unselectedSummaryTextColor;
                    i14 = 13;
                    i15 = 0;
                    o15 = null;
                    i10 = 0;
                    o10 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    api.W4.FontStyleExtensions.b(o9, i10, o11, Float.intBitsToFloat(i12), i13, i14, o15);
                case 12:
                    return;
            }
        }
    }
}
