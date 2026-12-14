package lowered.androidx.core.graphics;

/** androidx.core.graphics.CanvasKt */
public final class CanvasKt {

    /** withClip(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;)V */
    public static void withClip(Object arg1, float arg2, float arg3, float arg4, float arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipRect(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    bits1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg6).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withClip(Landroid/graphics/Canvas;IIIILkotlin/jvm/functions/Function1;)V */
    public static void withClip$2(Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipRect(arg2, arg3, arg4, arg5);
                    arg2 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg6).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(arg2);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(arg2);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(arg2);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(arg2);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withClip(Landroid/graphics/Canvas;Landroid/graphics/Path;Lkotlin/jvm/functions/Function1;)V */
    public static void withClip$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipPath(arg2);
                    iA1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    return;
                case 3:
                    arg3 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** withClip(Landroid/graphics/Canvas;Landroid/graphics/Rect;Lkotlin/jvm/functions/Function1;)V */
    public static void withClip$4(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipRect$2(arg2);
                    iA1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    return;
                case 3:
                    arg3 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** withClip(Landroid/graphics/Canvas;Landroid/graphics/RectF;Lkotlin/jvm/functions/Function1;)V */
    public static void withClip$5(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).clipRect(arg2);
                    iA1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    return;
                case 3:
                    arg3 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** withMatrix(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lkotlin/jvm/functions/Function1;)V */
    public static void withMatrix(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).concat(arg2);
                    iA1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    return;
                case 3:
                    arg3 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(iA1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** withMatrix$default(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void withMatrix$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = 1;
                    arg4 = arg4 & iA4;
                    if (arg4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) arg2).$init();
                case 2:
                    arg4 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).concat(arg2);
                case 3:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    api.kotlin.jvm.internal.o.b(iA4);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg4);
                    api.kotlin.jvm.internal.o.a(iA4);
                    return;
                case 5:
                    arg2 = caughtError;
                    api.kotlin.jvm.internal.o.b(iA4);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg4);
                    api.kotlin.jvm.internal.o.a(iA4);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withRotation(Landroid/graphics/Canvas;FFFLkotlin/jvm/functions/Function1;)V */
    public static void withRotation(Object arg1, float arg2, float arg3, float arg4, Object arg5) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    bits1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg5).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withRotation$default(Landroid/graphics/Canvas;FFFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void withRotation$default(Object arg1, float arg2, float arg3, float arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    bits1 = i0;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    bits2 = i0;
                case 4:
                    arg6 = arg6 & 4;
                    if (arg6 == 0) { block = 6; continue; }
                case 5:
                    bits3 = i0;
                case 6:
                    arg6 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).rotate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3));
                    bits1 = 1;
                case 7:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg5).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg6);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 9:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg6);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withSave(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V */
    public static void withSave(Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    i1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg2).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(i1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(i1);
                    return;
                case 3:
                    arg2 = caughtError;
                    api.kotlin.jvm.internal.o.b(i1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(i1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** withScale(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;)V */
    public static void withScale(Object arg1, float arg2, float arg3, float arg4, float arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    bits1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg6).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withScale$default(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void withScale$default(Object arg1, float arg2, float arg3, float arg4, float arg5, Object arg6, int arg7, Object arg8) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int bits3 = Float.floatToRawIntBits(arg4);
        int bits4 = Float.floatToRawIntBits(arg5);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA7 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg7 & 1;
                    i0 = 0x3f800000;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    bits1 = i0;
                case 2:
                    iA7 = arg7 & 2;
                    if (iA7 == 0) { block = 4; continue; }
                case 3:
                    bits2 = i0;
                case 4:
                    iA7 = arg7 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 6; continue; }
                case 5:
                    bits3 = i0;
                case 6:
                    arg7 = arg7 & 8;
                    if (arg7 == 0) { block = 8; continue; }
                case 7:
                    bits4 = i0;
                case 8:
                    arg7 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).scale(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    bits1 = 1;
                case 9:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg6).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 10:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg7);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 11:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg7);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withSkew(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;)V */
    public static void withSkew(Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).skew(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withSkew$default(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void withSkew$default(Object arg1, float arg2, float arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    bits1 = i0;
                case 2:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    bits2 = i0;
                case 4:
                    arg5 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).skew(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits1 = 1;
                case 5:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg5);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 7:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg5);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withTranslation(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;)V */
    public static void withTranslation(Object arg1, float arg2, float arg3, Object arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object oA2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits1 = 1;
                case 1:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 3:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** withTranslation$default(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V */
    public static void withTranslation$default(Object arg1, float arg2, float arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        Object o0 = null, oA2 = null;
        int i0 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA5 = arg5 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA5 == 0) { block = 2; continue; }
                case 1:
                    bits1 = i0;
                case 2:
                    arg5 = arg5 & 2;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    bits2 = i0;
                case 4:
                    arg5 = ((api.android.graphics.Canvas) arg1).save();
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    bits1 = 1;
                case 5:
                    try {
                        ((api.kotlin.jvm.functions.Function1) arg4).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg5);
                    api.kotlin.jvm.internal.o.a(bits1);
                    return;
                case 7:
                    oA2 = caughtError;
                    api.kotlin.jvm.internal.o.b(bits1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(arg5);
                    api.kotlin.jvm.internal.o.a(bits1);
                    throw (Throwable) oA2;
            }
        }
    }
}
