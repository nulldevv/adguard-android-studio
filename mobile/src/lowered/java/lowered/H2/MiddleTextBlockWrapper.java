package lowered.H2;

/** MiddleTextBlockWrapper.kt (H2.b) */
public final class MiddleTextBlockWrapper {

    /** <init>(Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;FFIZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Landroid/content/res/ColorStateList;Landroid/content/res/ColorStateList;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object titleColor, Object summaryColor, float titleTextSize, float summaryTextSize, int summaryMarginTop, int titleAllCaps, int summaryAllCaps, Object titleText, Object summaryText, Object disabledTitleTextColor, Object disabledSummaryTextColor, Object findTextViewById, Object getParentEnabled) throws Throwable {
        int bits3 = Float.floatToRawIntBits(titleTextSize);
        int bits4 = Float.floatToRawIntBits(summaryTextSize);
        Object o0 = null, o1 = null, o4 = null, o5 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null;
        int i2 = 0, i3 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        o0 = "findTextViewById";
        o15 = findTextViewById;
        api.kotlin.jvm.internal.Intrinsics.g(o15, o0);
        o0 = "getParentEnabled";
        o14 = getParentEnabled;
        api.kotlin.jvm.internal.Intrinsics.g(o14, o0);
        i2 = api.e.f.K6;
        i3 = api.e.f.I6;
        o1 = self;
        o4 = titleColor;
        o5 = summaryColor;
        i6 = bits3;
        i7 = bits4;
        i8 = summaryMarginTop;
        i9 = titleAllCaps;
        i10 = summaryAllCaps;
        o11 = titleText;
        o12 = summaryText;
        o13 = disabledTitleTextColor;
        o14 = disabledSummaryTextColor;
        o16 = getParentEnabled;
        ((api.H2.TextBlockWrapper) o1).$init(i2, i3, o4, o5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), i8, i9, i10, o11, o12, o13, o14, o15, o16);
        return;
    }

    /** n(Ljava/lang/CharSequence;)V */
    public static void n(Object self, Object summary) throws Throwable {
        Object o0 = null;
        o0 = "summary";
        api.kotlin.jvm.internal.Intrinsics.g(summary, o0);
        ((api.H2.TextBlockWrapper) self).i(summary);
        return;
    }

    /** o(Ljava/lang/Boolean;)V */
    public static void o(Object self, Object enabled) throws Throwable {
        ((api.H2.TextBlockWrapper) self).j(enabled);
        return;
    }

    /** p(Ljava/lang/CharSequence;)V */
    public static void p(Object self, Object title) throws Throwable {
        Object o0 = null;
        o0 = "title";
        api.kotlin.jvm.internal.Intrinsics.g(title, o0);
        ((api.H2.TextBlockWrapper) self).k(title);
        return;
    }

    /** q(Ljava/lang/Boolean;)V */
    public static void q(Object self, Object enabled) throws Throwable {
        ((api.H2.TextBlockWrapper) self).l(enabled);
        return;
    }
}
