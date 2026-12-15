package lowered.io.sentry.android.replay.util;

/** Views.kt (io.sentry.android.replay.util.a) */
public final class Views$a {
    /** Landroid/text/Layout; */
    public Object layout;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/text/Layout;)V */
    public static void initialize(Object self, Object layout) throws Throwable {
        Object o0 = null;
        o0 = "layout";
        api.kotlin.jvm.internal.Intrinsics.f(layout, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.util.Views$a) self).layout = layout;
        return;
    }

    /** a(I)I */
    public static int a(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = ((api.android.text.Layout) o0).getLineTop(line);
        return line;
    }

    /** b(II)F */
    public static float b(Object self, int line, int offset) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = Float.floatToRawIntBits(((api.android.text.Layout) oA1).getPrimaryHorizontal(offset));
        return Float.intBitsToFloat(line);
    }

    /** c(I)I */
    public static int c(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = ((api.android.text.Layout) o0).getLineBottom(line);
        return line;
    }

    /** d(I)I */
    public static int d(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = ((api.android.text.Layout) o0).getLineStart(line);
        return line;
    }

    /** e()I */
    public static int getLineCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        i0 = ((api.android.text.Layout) o0).getLineCount();
        return i0;
    }

    /** f()Ljava/lang/Integer; */
    public static Object getDominantTextColor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
                    o0 = ((api.android.text.Layout) o0).getText();
                    i0 = (o0 instanceof api.android.text.Spanned ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
                    o0 = ((api.android.text.Layout) o0).getText();
                    o2 = "null cannot be cast to non-null type android.text.Spanned";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o2);
                    o0 = bridge.Runtime.cast(o0, api.android.text.Spanned.class);
                    o3 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
                    o3 = ((api.android.text.Layout) o3).getText();
                    i3 = ((api.java.lang.CharSequence) o3).length();
                    o4 = api.android.text.style.ForegroundColorSpan.class;
                    i5 = 0;
                    o5 = null;
                    o0 = ((api.android.text.Spanned) o0).getSpans(i5, i3, o4);
                    o0 = bridge.Runtime.cast(o0, api.android.text.style.ForegroundColorSpan[].class);
                    o3 = "spans";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o3);
                    i3 = java.lang.reflect.Array.getLength(o0);
                    i4 = -2147483648;
                    o6 = o1;
                case 3:
                    if (i5 >= i3) { block = 10; continue; }
                case 4:
                    o7 = ((Object[]) o0)[i5];
                    o8 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
                    o8 = ((api.android.text.Layout) o8).getText();
                    api.kotlin.jvm.internal.Intrinsics.d(o8, o2);
                    o8 = bridge.Runtime.cast(o8, api.android.text.Spanned.class);
                    i8 = ((api.android.text.Spanned) o8).getSpanStart(o7);
                    o9 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
                    o9 = ((api.android.text.Layout) o9).getText();
                    api.kotlin.jvm.internal.Intrinsics.d(o9, o2);
                    o9 = bridge.Runtime.cast(o9, api.android.text.Spanned.class);
                    i9 = ((api.android.text.Spanned) o9).getSpanEnd(o7);
                    i10 = -1;
                    if (i8 == i10) { block = 9; continue; }
                case 5:
                    if (i9 != i10) { block = 7; continue; }
                case 6:
                    block = 9; continue;
                case 7:
                    i9 = i9 - i8;
                    if (i9 <= i4) { block = 9; continue; }
                case 8:
                    i4 = ((api.android.text.style.ForegroundColorSpan) o7).getForegroundColor();
                    o6 = api.java.lang.Integer.valueOf(i4);
                    i4 = i9;
                case 9:
                    i5 = i5 + 1;
                    block = 3; continue;
                case 10:
                    if (o6 == null) { block = 12; continue; }
                case 11:
                    i0 = ((api.java.lang.Integer) o6).intValue();
                    i0 = api.io.sentry.android.replay.util.Views$p.e(i0);
                    o1 = api.java.lang.Integer.valueOf(i0);
                case 12:
                    return o1;
            }
        }
    }

    /** g(I)I */
    public static int g(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = ((api.android.text.Layout) o0).getLineVisibleEnd(line);
        return line;
    }

    /** h(I)I */
    public static int h(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Views$a) self).layout;
        line = ((api.android.text.Layout) o0).getEllipsisCount(line);
        return line;
    }
}
