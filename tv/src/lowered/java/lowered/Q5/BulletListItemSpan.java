package lowered.Q5;

/** BulletListItemSpan.java (Q5.b) */
public final class BulletListItemSpan {
    public static boolean m;
    /** LO5/c; */
    public Object e;
    /** Landroid/graphics/Paint; */
    public Object i;
    /** Landroid/graphics/RectF; */
    public Object j;
    /** Landroid/graphics/Rect; */
    public Object k;
    public int l;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        api.Q5.BulletListItemSpan.m = i0;
        return;
    }

    /** <init>(LO5/c;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = api.Q5.ObjectsPool.a();
        ((api.Q5.BulletListItemSpan) self).i = o0;
        o0 = api.Q5.ObjectsPool.c();
        ((api.Q5.BulletListItemSpan) self).j = o0;
        o0 = api.Q5.ObjectsPool.b();
        ((api.Q5.BulletListItemSpan) self).k = o0;
        ((api.Q5.BulletListItemSpan) self).e = arg1;
        ((api.Q5.BulletListItemSpan) self).l = arg2;
        return;
    }

    /** drawLeadingMargin(Landroid/graphics/Canvas;Landroid/graphics/Paint;IIIIILjava/lang/CharSequence;IIZLandroid/text/Layout;)V */
    public static void drawLeadingMargin(Object self, Object arg1, Object arg2, int arg3, int arg4, int arg5, int arg6, int arg7, Object arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object oA3 = null, oA4 = null, oA5 = null, oA7 = null, oA9 = null;
        int iA2 = 0, iA8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg11 == 0) { block = 24; continue; }
                case 1:
                    arg5 = api.U5.LeadingMarginUtils.b(arg9, arg8, self);
                    if (arg5 != 0) { block = 3; continue; }
                case 2:
                    block = 24; continue;
                case 3:
                    oA5 = ((api.Q5.BulletListItemSpan) self).i;
                    ((api.android.graphics.Paint) oA5).set(arg2);
                    arg2 = ((api.Q5.BulletListItemSpan) self).e;
                    oA5 = ((api.Q5.BulletListItemSpan) self).i;
                    ((api.O5.MarkwonTheme) arg2).g(oA5);
                    iA2 = ((api.android.graphics.Canvas) arg1).save();
                case 4:
                    try {
                        oA5 = ((api.Q5.BulletListItemSpan) self).e;
                        arg5 = ((api.O5.MarkwonTheme) oA5).j();
                        oA7 = ((api.Q5.BulletListItemSpan) self).i;
                        arg7 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA7).descent());
                        arg8 = ((api.Q5.BulletListItemSpan) self).i;
                        iA8 = Float.floatToRawIntBits(((api.android.graphics.Paint) arg8).ascent());
                        arg7 = Float.floatToRawIntBits(Float.intBitsToFloat(arg7) - Float.intBitsToFloat(iA8));
                        iA8 = 0x3f000000;
                        arg7 = Float.floatToRawIntBits(Float.intBitsToFloat(arg7) + Float.intBitsToFloat(iA8));
                        arg7 = (int) Float.intBitsToFloat(arg7);
                        oA9 = ((api.Q5.BulletListItemSpan) self).e;
                        arg7 = ((api.O5.MarkwonTheme) oA9).l(arg7);
                        arg9 = arg5 - arg7;
                        arg9 = arg9 / 2;
                        arg10 = api.Q5.BulletListItemSpan.m;
                        if (arg10 == 0) { block = 10; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        if (arg4 >= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        arg10 = ((api.android.text.Layout) arg12).getWidth();
                        arg11 = ((api.Q5.BulletListItemSpan) self).l;
                        arg5 = arg5 * arg11;
                        arg10 = arg10 - arg5;
                        arg5 = arg3 - arg10;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        oA3 = caughtError;
                        block = 23; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        arg10 = ((api.Q5.BulletListItemSpan) self).l;
                        arg5 = arg5 * arg10;
                        arg5 = arg5 - arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        arg9 = arg9 * arg4;
                        arg3 = arg3 + arg9;
                        arg9 = arg4 * arg7;
                        arg9 = arg9 + arg3;
                        arg10 = api.java.lang.Math.min(arg3, arg9);
                        arg4 = arg4 * arg5;
                        arg10 = arg10 + arg4;
                        arg3 = api.java.lang.Math.max(arg3, arg9);
                        arg3 = arg3 + arg4;
                        block = 14; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        if (arg4 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        arg3 = arg3 + arg9;
                        arg10 = arg3;
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        arg3 = arg3 - arg5;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        arg3 = arg10 + arg7;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        oA4 = ((api.Q5.BulletListItemSpan) self).i;
                        arg4 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA4).descent());
                        oA5 = ((api.Q5.BulletListItemSpan) self).i;
                        arg5 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA5).ascent());
                        arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) + Float.intBitsToFloat(arg5));
                        arg5 = 0x40000000;
                        arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(arg5));
                        arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) + Float.intBitsToFloat(iA8));
                        arg4 = (int) Float.intBitsToFloat(arg4);
                        arg6 = arg6 + arg4;
                        arg4 = arg7 / 2;
                        arg6 = arg6 - arg4;
                        arg7 = arg7 + arg6;
                        arg4 = ((api.Q5.BulletListItemSpan) self).l;
                        if (arg4 == 0) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        arg5 = 1;
                        if (arg4 != arg5) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        oA4 = ((api.Q5.BulletListItemSpan) self).k;
                        ((api.android.graphics.Rect) oA4).set(arg10, arg6, arg3, arg7);
                        oA3 = ((api.Q5.BulletListItemSpan) self).i;
                        oA4 = api.android.graphics.Paint$Style.FILL;
                        ((api.android.graphics.Paint) oA3).setStyle(oA4);
                        oA3 = ((api.Q5.BulletListItemSpan) self).k;
                        oA4 = ((api.Q5.BulletListItemSpan) self).i;
                        ((api.android.graphics.Canvas) arg1).drawRect$2(oA3, oA4);
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        oA4 = ((api.Q5.BulletListItemSpan) self).j;
                        arg5 = Float.floatToRawIntBits((float) arg10);
                        arg6 = Float.floatToRawIntBits((float) arg6);
                        arg3 = Float.floatToRawIntBits((float) arg3);
                        arg7 = Float.floatToRawIntBits((float) arg7);
                        ((api.android.graphics.RectF) oA4).set(Float.intBitsToFloat(arg5), Float.intBitsToFloat(arg6), Float.intBitsToFloat(arg3), Float.intBitsToFloat(arg7));
                        arg3 = ((api.Q5.BulletListItemSpan) self).l;
                        if (arg3 != 0) { block = 20; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        oA3 = api.android.graphics.Paint$Style.FILL;
                        block = 21; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        oA3 = api.android.graphics.Paint$Style.STROKE;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        oA4 = ((api.Q5.BulletListItemSpan) self).i;
                        ((api.android.graphics.Paint) oA4).setStyle(oA3);
                        oA3 = ((api.Q5.BulletListItemSpan) self).j;
                        oA4 = ((api.Q5.BulletListItemSpan) self).i;
                        ((api.android.graphics.Canvas) arg1).drawOval(oA3, oA4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(iA2);
                    return;
                case 23:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(iA2);
                    throw (Throwable) oA3;
                case 24:
                    return;
            }
        }
    }

    /** getLeadingMargin(Z)I */
    public static int getLeadingMargin(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.Q5.BulletListItemSpan) self).e;
        arg1 = ((api.O5.MarkwonTheme) oA1).j();
        return arg1;
    }
}
