package lowered.androidx.print;

/** PrintHelper.java (androidx.print.PrintHelper) */
public final class PrintHelper {
    public static final int COLOR_MODE_COLOR = 2;
    public static final int COLOR_MODE_MONOCHROME = 1;
    public static final boolean IS_MIN_MARGINS_HANDLING_CORRECT = false;
    public static final String LOG_TAG = "PrintHelper";
    public static final int MAX_PRINT_SIZE = 3500;
    public static final int ORIENTATION_LANDSCAPE = 1;
    public static final int ORIENTATION_PORTRAIT = 2;
    public static final boolean PRINT_ACTIVITY_RESPECTS_ORIENTATION = false;
    public static final int SCALE_MODE_FILL = 2;
    public static final int SCALE_MODE_FIT = 1;
    public int mColorMode;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/graphics/BitmapFactory$Options; */
    public Object mDecodeOptions;
    /** Ljava/lang/Object; */
    public Object mLock;
    public int mOrientation;
    public int mScaleMode;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        int i0 = 0;
        i0 = 1;
        api.androidx.print.PrintHelper.PRINT_ACTIVITY_RESPECTS_ORIENTATION = i0;
        api.androidx.print.PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT = i0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.print.PrintHelper) self).mDecodeOptions = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        ((api.androidx.print.PrintHelper) self).mLock = o0;
        i0 = 2;
        ((api.androidx.print.PrintHelper) self).mScaleMode = i0;
        ((api.androidx.print.PrintHelper) self).mColorMode = i0;
        i0 = 1;
        ((api.androidx.print.PrintHelper) self).mOrientation = i0;
        ((api.androidx.print.PrintHelper) self).mContext = arg1;
        return;
    }

    /** convertBitmapForColorMode(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap; */
    public static Object convertBitmapForColorMode(Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i3 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg2 == i0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg2 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i0 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    o1 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    oA1 = api.android.graphics.Bitmap.createBitmap(arg2, i0, o1);
                    o0 = api.android.graphics.Canvas.$allocate();
                    ((api.android.graphics.Canvas) o0).$init(oA1);
                    o1 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o1).$init();
                    o2 = api.android.graphics.ColorMatrix.$allocate();
                    ((api.android.graphics.ColorMatrix) o2).$init();
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.ColorMatrix) o2).setSaturation(Float.intBitsToFloat(i3));
                    o4 = api.android.graphics.ColorMatrixColorFilter.$allocate();
                    ((api.android.graphics.ColorMatrixColorFilter) o4).$init(o2);
                    ((api.android.graphics.Paint) o1).setColorFilter(o4);
                    ((api.android.graphics.Canvas) o0).drawBitmap(arg1, Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), o1);
                    iA0 = 0;
                    arg1 = null;
                    ((api.android.graphics.Canvas) o0).setBitmap(arg1);
                    return oA1;
            }
        }
    }

    /** copyAttributes(Landroid/print/PrintAttributes;)Landroid/print/PrintAttributes$Builder; */
    public static Object copyAttributes(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.print.PrintAttributes$Builder.$allocate();
                    ((api.android.print.PrintAttributes$Builder) o0).$init();
                    o1 = ((api.android.print.PrintAttributes) arg1).getMediaSize();
                    o0 = ((api.android.print.PrintAttributes$Builder) o0).setMediaSize(o1);
                    o1 = ((api.android.print.PrintAttributes) arg1).getResolution();
                    o0 = ((api.android.print.PrintAttributes$Builder) o0).setResolution(o1);
                    o1 = ((api.android.print.PrintAttributes) arg1).getMinMargins();
                    o0 = ((api.android.print.PrintAttributes$Builder) o0).setMinMargins(o1);
                    i1 = ((api.android.print.PrintAttributes) arg1).getColorMode();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.android.print.PrintAttributes) arg1).getColorMode();
                    ((api.android.print.PrintAttributes$Builder) o0).setColorMode(i1);
                case 2:
                    i1 = ((api.android.print.PrintAttributes) arg1).getDuplexMode();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA0 = ((api.android.print.PrintAttributes) arg1).getDuplexMode();
                    ((api.android.print.PrintAttributes$Builder) o0).setDuplexMode(iA0);
                case 4:
                    return o0;
            }
        }
    }

    /** getMatrix(IILandroid/graphics/RectF;I)Landroid/graphics/Matrix; */
    public static Object getMatrix(int arg1, int arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).width());
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg1));
                    i2 = 2;
                    if (arg4 != i2) { block = 2; continue; }
                case 1:
                    arg4 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).height());
                    i2 = Float.floatToRawIntBits((float) arg2);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i2));
                    arg4 = Float.floatToRawIntBits(api.java.lang.Math.max(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg4)));
                    block = 3; continue;
                case 2:
                    arg4 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).height());
                    i2 = Float.floatToRawIntBits((float) arg2);
                    arg4 = Float.floatToRawIntBits(Float.intBitsToFloat(arg4) / Float.intBitsToFloat(i2));
                    arg4 = Float.floatToRawIntBits(api.java.lang.Math.min(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg4)));
                case 3:
                    ((api.android.graphics.Matrix) o0).postScale(Float.intBitsToFloat(arg4), Float.intBitsToFloat(arg4));
                    i1 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).width());
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) * Float.intBitsToFloat(arg4));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(arg1));
                    arg1 = 0x40000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(arg1));
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg3).height());
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(Float.intBitsToFloat(arg2) * Float.intBitsToFloat(arg4));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(arg2));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) / Float.intBitsToFloat(arg1));
                    ((api.android.graphics.Matrix) o0).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA2));
                    return o0;
            }
        }
    }

    /** isPortrait(Landroid/graphics/Bitmap;)Z */
    public static int isPortrait(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    iA0 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    if (i0 > iA0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** loadBitmap(Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap; */
    public static Object loadBitmap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "close fail ";
                    o1 = "PrintHelper";
                    if (arg1 == null) { block = 17; continue; }
                case 1:
                    o2 = ((api.androidx.print.PrintHelper) self).mContext;
                    if (o2 == null) { block = 17; continue; }
                case 2:
                    i3 = 0;
                    o3 = null;
                case 3:
                    try {
                        o2 = ((api.android.content.Context) o2).getContentResolver();
                        arg1 = ((api.android.content.ContentResolver) o2).openInputStream(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 4:
                    try {
                        arg2 = api.android.graphics.BitmapFactory.decodeStream(arg1, o3, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 10; continue;
                    }
                case 5:
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    try {
                        ((api.java.io.InputStream) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    block = 9; continue;
                case 8:
                    arg1 = caughtError;
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o0, arg1);
                case 9:
                    return arg2;
                case 10:
                    arg2 = caughtError;
                    o3 = arg1;
                    block = 12; continue;
                case 11:
                    arg2 = caughtError;
                case 12:
                    if (o3 == null) { block = 16; continue; }
                case 13:
                    try {
                        ((api.java.io.InputStream) o3).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    block = 16; continue;
                case 15:
                    arg1 = caughtError;
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o0, arg1);
                case 16:
                    throw (Throwable) arg2;
                case 17:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "bad argument to loadBitmap";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** systemSupportsPrint()Z */
    public static int systemSupportsPrint() throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** getColorMode()I */
    public static int getColorMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.print.PrintHelper) self).mColorMode;
        return i0;
    }

    /** getOrientation()I */
    public static int getOrientation(Object self) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.print.PrintHelper) self).mOrientation;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                case 2:
                    return i0;
            }
        }
    }

    /** getScaleMode()I */
    public static int getScaleMode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.print.PrintHelper) self).mScaleMode;
        return i0;
    }

    /** loadConstrainedBitmap(Landroid/net/Uri;)Landroid/graphics/Bitmap; */
    public static Object loadConstrainedBitmap(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 28; continue; }
                case 1:
                    o0 = ((api.androidx.print.PrintHelper) self).mContext;
                    if (o0 == null) { block = 28; continue; }
                case 2:
                    o0 = api.android.graphics.BitmapFactory$Options.$allocate();
                    ((api.android.graphics.BitmapFactory$Options) o0).$init();
                    i1 = 1;
                    ((api.android.graphics.BitmapFactory$Options) o0).inJustDecodeBounds = i1;
                    ((api.androidx.print.PrintHelper) self).loadBitmap(arg1, o0);
                    i2 = ((api.android.graphics.BitmapFactory$Options) o0).outWidth;
                    i0 = ((api.android.graphics.BitmapFactory$Options) o0).outHeight;
                    i3 = 0;
                    o3 = null;
                    if (i2 <= 0) { block = 27; continue; }
                case 3:
                    if (i0 > 0) { block = 5; continue; }
                case 4:
                    block = 27; continue;
                case 5:
                    i4 = api.java.lang.Math.max(i2, i0);
                    i5 = i1;
                case 6:
                    i6 = 3500;
                    if (i4 <= i6) { block = 8; continue; }
                case 7:
                    i4 = i4 >>> 1;
                    i5 = i5 << 1;
                    block = 6; continue;
                case 8:
                    if (i5 <= 0) { block = 27; continue; }
                case 9:
                    i0 = api.java.lang.Math.min(i2, i0);
                    i0 = i0 / i5;
                    if (i0 > 0) { block = 11; continue; }
                case 10:
                    block = 27; continue;
                case 11:
                    o0 = ((api.androidx.print.PrintHelper) self).mLock;
                    bridge.Runtime.lock(o0);
                case 12:
                    try {
                        o2 = api.android.graphics.BitmapFactory$Options.$allocate();
                        ((api.android.graphics.BitmapFactory$Options) o2).$init();
                        ((api.androidx.print.PrintHelper) self).mDecodeOptions = o2;
                        ((api.android.graphics.BitmapFactory$Options) o2).inMutable = i1;
                        ((api.android.graphics.BitmapFactory$Options) o2).inSampleSize = i5;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 13:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper) self).loadBitmap(arg1, o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 14:
                    o0 = ((api.androidx.print.PrintHelper) self).mLock;
                    bridge.Runtime.lock(o0);
                case 15:
                    try {
                        ((api.androidx.print.PrintHelper) self).mDecodeOptions = o3;
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 16:
                    try {
                        arg1 = caughtError;
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 16; continue;
                    }
                case 17:
                    throw (Throwable) arg1;
                case 18:
                    arg1 = caughtError;
                    o1 = ((api.androidx.print.PrintHelper) self).mLock;
                    bridge.Runtime.lock(o1);
                case 19:
                    try {
                        ((api.androidx.print.PrintHelper) self).mDecodeOptions = o3;
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 20:
                    throw (Throwable) arg1;
                case 21:
                    arg1 = caughtError;
                case 22:
                    try {
                        bridge.Runtime.unlock(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 21; continue;
                    }
                case 23:
                    throw (Throwable) arg1;
                case 24:
                    arg1 = caughtError;
                case 25:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 24; continue;
                    }
                case 26:
                    throw (Throwable) arg1;
                case 27:
                    return o3;
                case 28:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "bad argument to getScaledBitmap";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** printBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)V */
    public static void printBitmap(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.print.PrintHelper) self).printBitmap(arg1, arg2, o0);
        return;
    }

    /** printBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;Landroidx/print/PrintHelper$OnPrintFinishCallback;)V */
    public static void printBitmap$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = ((api.androidx.print.PrintHelper) self).mContext;
                    o1 = "print";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.print.PrintManager.class);
                    i1 = api.androidx.print.PrintHelper.isPortrait(arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = api.android.print.PrintAttributes$MediaSize.UNKNOWN_PORTRAIT;
                    block = 5; continue;
                case 4:
                    o1 = api.android.print.PrintAttributes$MediaSize.UNKNOWN_LANDSCAPE;
                case 5:
                    o2 = api.android.print.PrintAttributes$Builder.$allocate();
                    ((api.android.print.PrintAttributes$Builder) o2).$init();
                    o1 = ((api.android.print.PrintAttributes$Builder) o2).setMediaSize(o1);
                    i2 = ((api.androidx.print.PrintHelper) self).mColorMode;
                    o1 = ((api.android.print.PrintAttributes$Builder) o1).setColorMode(i2);
                    o1 = ((api.android.print.PrintAttributes$Builder) o1).build();
                    o8 = api.androidx.print.PrintHelper$PrintBitmapAdapter.$allocate();
                    i5 = ((api.androidx.print.PrintHelper) self).mScaleMode;
                    o2 = o8;
                    o3 = self;
                    o4 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    ((api.androidx.print.PrintHelper$PrintBitmapAdapter) o2).$init(o3, o4, i5, o6, o7);
                    ((api.android.print.PrintManager) o0).print(arg1, o8, o1);
                    return;
            }
        }
    }

    /** printBitmap(Ljava/lang/String;Landroid/net/Uri;)V */
    public static void printBitmap$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.print.PrintHelper) self).printBitmap$2(arg1, arg2, o0);
        return;
    }

    /** printBitmap(Ljava/lang/String;Landroid/net/Uri;Landroidx/print/PrintHelper$OnPrintFinishCallback;)V */
    public static void printBitmap$4(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = api.androidx.print.PrintHelper$PrintUriAdapter.$allocate();
                    i5 = ((api.androidx.print.PrintHelper) self).mScaleMode;
                    o0 = o6;
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) o0).$init(o1, o2, o3, o4, i5);
                    arg2 = ((api.androidx.print.PrintHelper) self).mContext;
                    arg3 = "print";
                    arg2 = ((api.android.content.Context) arg2).getSystemService(arg3);
                    arg2 = bridge.Runtime.cast(arg2, api.android.print.PrintManager.class);
                    arg3 = api.android.print.PrintAttributes$Builder.$allocate();
                    ((api.android.print.PrintAttributes$Builder) arg3).$init();
                    i0 = ((api.androidx.print.PrintHelper) self).mColorMode;
                    ((api.android.print.PrintAttributes$Builder) arg3).setColorMode(i0);
                    i0 = ((api.androidx.print.PrintHelper) self).mOrientation;
                    i1 = 1;
                    if (i0 == i1) { block = 5; continue; }
                case 1:
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i1 = 2;
                    if (i0 != i1) { block = 6; continue; }
                case 4:
                    o0 = api.android.print.PrintAttributes$MediaSize.UNKNOWN_PORTRAIT;
                    ((api.android.print.PrintAttributes$Builder) arg3).setMediaSize(o0);
                    block = 6; continue;
                case 5:
                    o0 = api.android.print.PrintAttributes$MediaSize.UNKNOWN_LANDSCAPE;
                    ((api.android.print.PrintAttributes$Builder) arg3).setMediaSize(o0);
                case 6:
                    arg3 = ((api.android.print.PrintAttributes$Builder) arg3).build();
                    ((api.android.print.PrintManager) arg2).print(arg1, o6, arg3);
                    return;
            }
        }
    }

    /** setColorMode(I)V */
    public static void setColorMode(Object self, int arg1) throws Throwable {
        ((api.androidx.print.PrintHelper) self).mColorMode = arg1;
        return;
    }

    /** setOrientation(I)V */
    public static void setOrientation(Object self, int arg1) throws Throwable {
        ((api.androidx.print.PrintHelper) self).mOrientation = arg1;
        return;
    }

    /** setScaleMode(I)V */
    public static void setScaleMode(Object self, int arg1) throws Throwable {
        ((api.androidx.print.PrintHelper) self).mScaleMode = arg1;
        return;
    }

    /** writeBitmap(Landroid/print/PrintAttributes;ILandroid/graphics/Bitmap;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V */
    public static void writeBitmap(Object self, Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.print.PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o5 = arg1;
                    block = 3; continue;
                case 2:
                    o0 = api.androidx.print.PrintHelper.copyAttributes(arg1);
                    o2 = api.android.print.PrintAttributes$Margins.$allocate();
                    ((api.android.print.PrintAttributes$Margins) o2).$init(i1, i1, i1, i1);
                    o0 = ((api.android.print.PrintAttributes$Builder) o0).setMinMargins(o2);
                    o0 = ((api.android.print.PrintAttributes$Builder) o0).build();
                    o5 = o0;
                case 3:
                    o0 = api.androidx.print.PrintHelper$1.$allocate();
                    o2 = o0;
                    o3 = self;
                    o4 = arg5;
                    o6 = arg3;
                    o7 = arg1;
                    i8 = arg2;
                    o9 = arg4;
                    o10 = arg6;
                    ((api.androidx.print.PrintHelper$1) o2).$init(o3, o4, o5, o6, o7, i8, o9, o10);
                    o1 = new api.java.lang.Void[i1];
                    ((api.android.os.AsyncTask) o0).execute(o1);
                    return;
            }
        }
    }
}
