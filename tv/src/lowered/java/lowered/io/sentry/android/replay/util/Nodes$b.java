package lowered.io.sentry.android.replay.util;

/** Nodes.kt (io.sentry.android.replay.util.b) */
public final class Nodes$b {
    /** Landroidx/compose/ui/text/TextLayoutResult; */
    public Object layout;
    public boolean hasFillModifier;

    /** <init>(Landroidx/compose/ui/text/TextLayoutResult;Z)V */
    public static void initialize(Object self, Object layout, int hasFillModifier) throws Throwable {
        Object o0 = null;
        o0 = "layout";
        api.kotlin.jvm.internal.Intrinsics.f(layout, o0);
        ((api.java.lang.Object) self).$init();
        ((api.io.sentry.android.replay.util.Nodes$b) self).layout = layout;
        ((api.io.sentry.android.replay.util.Nodes$b) self).hasFillModifier = hasFillModifier;
        return;
    }

    /** a(I)I */
    public static int a(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        line = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineTop(line));
        line = api.D6.a.d(Float.intBitsToFloat(line));
        return line;
    }

    /** b(II)F */
    public static float b(Object self, int line, int offset) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
                    i1 = 1;
                    offset = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getHorizontalPosition(offset, i1));
                    i0 = ((api.io.sentry.android.replay.util.Nodes$b) self).hasFillModifier;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.io.sentry.android.replay.util.Nodes$b) self).getLineCount();
                    if (i0 != i1) { block = 3; continue; }
                case 2:
                    o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
                    line = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineLeft(line));
                    offset = Float.floatToRawIntBits(Float.intBitsToFloat(offset) - Float.intBitsToFloat(line));
                case 3:
                    return Float.intBitsToFloat(offset);
            }
        }
    }

    /** c(I)I */
    public static int c(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        line = Float.floatToRawIntBits(((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineBottom(line));
        line = api.D6.a.d(Float.intBitsToFloat(line));
        return line;
    }

    /** d(I)I */
    public static int d(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        line = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineStart(line);
        return line;
    }

    /** e()I */
    public static int getLineCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        i0 = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineCount();
        return i0;
    }

    /** f()Ljava/lang/Integer; */
    public static Object getDominantTextColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** g(I)I */
    public static int g(Object self, int line) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        i1 = 1;
        line = ((api.androidx.compose.ui.text.TextLayoutResult) o0).getLineEnd(line, i1);
        return line;
    }

    /** h(I)I */
    public static int h(Object self, int line) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.android.replay.util.Nodes$b) self).layout;
        line = ((api.androidx.compose.ui.text.TextLayoutResult) o0).isLineEllipsized(line);
        return line;
    }
}
