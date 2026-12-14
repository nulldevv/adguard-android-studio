package lowered.io.sentry.android.replay.util;

/** io.sentry.android.replay.util.b */
public final class b {
    /** Landroidx/compose/ui/text/TextLayoutResult; */
    public Object a;
    public boolean b;

    /** <init>(Landroidx/compose/ui/text/TextLayoutResult;Z)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        o0 = "layout";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.util.b) self).a = arg1;
        ((api.io.sentry.android.replay.util.b) self).b = arg2;
        return;
    }

    /** a(I)I */
    public static int a(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        arg1 = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineTop(arg1));
        arg1 = api.D6.a.d(Float.intBitsToFloat(arg1));
        return arg1;
    }

    /** b(II)F */
    public static float b(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.util.b) self).a;
                    i1 = 1;
                    arg2 = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getHorizontalPosition(arg2, i1));
                    i0 = ((api.io.sentry.android.replay.util.b) self).b;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.replay.util.b) self).e();
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.replay.util.b) self).a;
                    arg1 = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineLeft(arg1));
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) - Float.intBitsToFloat(arg1));
                case 3:
                    return Float.intBitsToFloat(arg2);
            }
        }
    }

    /** c(I)I */
    public static int c(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        arg1 = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineBottom(arg1));
        arg1 = api.D6.a.d(Float.intBitsToFloat(arg1));
        return arg1;
    }

    /** d(I)I */
    public static int d(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        arg1 = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineStart(arg1);
        return arg1;
    }

    /** e()I */
    public static int e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        i0 = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineCount();
        return i0;
    }

    /** f()Ljava/lang/Integer; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g(I)I */
    public static int g(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        i1 = 1;
        arg1 = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineEnd(arg1, i1);
        return arg1;
    }

    /** h(I)I */
    public static int h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.b) self).a;
        arg1 = ((api.androidx.compose.ui.text.TextLayoutResult) o0).isLineEllipsized(arg1);
        return arg1;
    }
}
