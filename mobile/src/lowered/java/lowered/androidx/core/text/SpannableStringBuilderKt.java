package lowered.androidx.core.text;

/** androidx.core.text.SpannableStringBuilderKt */
public final class SpannableStringBuilderKt {

    /** backgroundColor(Landroid/text/SpannableStringBuilder;ILkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object backgroundColor(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.android.text.style.BackgroundColorSpan.$allocate();
        ((api.android.text.style.BackgroundColorSpan) o0).$init(arg2);
        arg2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        iA2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i1 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, arg2, iA2, i1);
        return arg1;
    }

    /** bold(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object bold(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.StyleSpan.$allocate();
        i1 = 1;
        ((api.android.text.style.StyleSpan) o0).$init(i1);
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }

    /** buildSpannedString(Lkotlin/jvm/functions/Function1;)Landroid/text/SpannedString; */
    public static Object buildSpannedString(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.android.text.SpannableStringBuilder.$allocate();
        ((api.android.text.SpannableStringBuilder) o0).$init();
        ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
        arg1 = api.android.text.SpannedString.$allocate();
        ((api.android.text.SpannedString) arg1).$init(o0);
        return arg1;
    }

    /** color(Landroid/text/SpannableStringBuilder;ILkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object color(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.android.text.style.ForegroundColorSpan.$allocate();
        ((api.android.text.style.ForegroundColorSpan) o0).$init(arg2);
        arg2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        iA2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i1 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, arg2, iA2, i1);
        return arg1;
    }

    /** inSpans(Landroid/text/SpannableStringBuilder;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object inSpans(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        i0 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        iA2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i1 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(arg2, i0, iA2, i1);
        return arg1;
    }

    /** inSpans(Landroid/text/SpannableStringBuilder;[Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object inSpans$2(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.text.SpannableStringBuilder) arg1).length();
                    ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    iA2 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= iA2) { block = 3; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = ((api.android.text.SpannableStringBuilder) arg1).length();
                    i4 = 17;
                    ((api.android.text.SpannableStringBuilder) arg1).setSpan(o2, i0, i3, i4);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return arg1;
            }
        }
    }

    /** italic(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object italic(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.StyleSpan.$allocate();
        i1 = 2;
        ((api.android.text.style.StyleSpan) o0).$init(i1);
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }

    /** scale(Landroid/text/SpannableStringBuilder;FLkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object scale(Object arg1, float arg2, Object arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int i1 = 0, iA2 = 0;
        o0 = api.android.text.style.RelativeSizeSpan.$allocate();
        ((api.android.text.style.RelativeSizeSpan) o0).$init(Float.intBitsToFloat(bits1));
        bits1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
        iA2 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i1 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, bits1, iA2, i1);
        return arg1;
    }

    /** strikeThrough(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object strikeThrough(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.StrikethroughSpan.$allocate();
        ((api.android.text.style.StrikethroughSpan) o0).$init();
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }

    /** subscript(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object subscript(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.SubscriptSpan.$allocate();
        ((api.android.text.style.SubscriptSpan) o0).$init();
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }

    /** superscript(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object superscript(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.SuperscriptSpan.$allocate();
        ((api.android.text.style.SuperscriptSpan) o0).$init();
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }

    /** underline(Landroid/text/SpannableStringBuilder;Lkotlin/jvm/functions/Function1;)Landroid/text/SpannableStringBuilder; */
    public static Object underline(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        o0 = api.android.text.style.UnderlineSpan.$allocate();
        ((api.android.text.style.UnderlineSpan) o0).$init();
        i1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
        iA1 = ((api.android.text.SpannableStringBuilder) arg1).length();
        i2 = 17;
        ((api.android.text.SpannableStringBuilder) arg1).setSpan(o0, i1, iA1, i2);
        return arg1;
    }
}
