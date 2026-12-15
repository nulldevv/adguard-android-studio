package lowered.androidx.appcompat.widget;

/** AppCompatTextViewAutoSizeHelper.java (androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) */
public final class AppCompatTextViewAutoSizeHelper {
    public static final int DEFAULT_AUTO_SIZE_GRANULARITY_IN_PX = 1;
    public static final int DEFAULT_AUTO_SIZE_MAX_TEXT_SIZE_IN_SP = 112;
    public static final int DEFAULT_AUTO_SIZE_MIN_TEXT_SIZE_IN_SP = 12;
    public static final String TAG = "ACTVAutoSizeHelper";
    /** Landroid/graphics/RectF; */
    public static Object TEMP_RECTF;
    public static final float UNSET_AUTO_SIZE_UNIFORM_CONFIGURATION_VALUE = -0x1.0000000000000p+0f;
    public static final int VERY_WIDE = 1048576;
    /** Ljava/util/concurrent/ConcurrentHashMap; */
    public static Object sTextViewMethodByNameCache;
    public float mAutoSizeMaxTextSizeInPx;
    public float mAutoSizeMinTextSizeInPx;
    public float mAutoSizeStepGranularityInPx;
    /** [I */
    public int[] mAutoSizeTextSizesInPx;
    public int mAutoSizeTextType;
    /** Landroid/content/Context; */
    public Object mContext;
    public boolean mHasPresetAutoSizeValues;
    /** Landroidx/appcompat/widget/AppCompatTextViewAutoSizeHelper$Impl; */
    public Object mImpl;
    public boolean mNeedsAutoSizeText;
    /** Landroid/text/TextPaint; */
    public Object mTempTextPaint;
    /** Landroid/widget/TextView; */
    public Object mTextView;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.android.graphics.RectF.$allocate();
        ((api.android.graphics.RectF) o0).$init();
        api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.TEMP_RECTF = o0;
        o0 = api.java.util.concurrent.ConcurrentHashMap.$allocate();
        ((api.java.util.concurrent.ConcurrentHashMap) o0).$init();
        api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache = o0;
        return;
    }

    /** <init>(Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = i0;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i0;
                    i1 = -1082130432;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx = Float.intBitsToFloat(i1);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx = Float.intBitsToFloat(i1);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx = Float.intBitsToFloat(i1);
                    o1 = new int[i0];
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx = o1;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues = i0;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView = arg1;
                    arg1 = ((api.android.view.View) arg1).getContext();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext = arg1;
                    iA1 = api.android.os.Build$VERSION.SDK_INT;
                    i0 = 29;
                    if (iA1 < i0) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl29.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl29) arg1).$init();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mImpl = arg1;
                    block = 3; continue;
                case 2:
                    arg1 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl23.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl23) arg1).$init();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mImpl = arg1;
                case 3:
                    return;
            }
        }
    }

    /** cleanupAutoSizePresetSizes([I)[I */
    public static Object cleanupAutoSizePresetSizes(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    api.java.util.Arrays.sort(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i0) { block = 8; continue; }
                case 4:
                    i4 = ((int[]) arg1)[i3];
                    if (i4 <= 0) { block = 7; continue; }
                case 5:
                    o5 = api.java.lang.Integer.valueOf(i4);
                    i5 = api.java.util.Collections.binarySearch(o1, o5);
                    if (i5 >= 0) { block = 7; continue; }
                case 6:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    ((api.java.util.List) o1).add(o4);
                case 7:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 8:
                    i3 = ((api.java.util.List) o1).size();
                    if (i0 != i3) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    iA1 = ((api.java.util.List) o1).size();
                    o0 = new int[iA1];
                case 11:
                    if (i2 >= iA1) { block = 13; continue; }
                case 12:
                    o3 = ((api.java.util.List) o1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    ((int[]) o0)[i2] = i3;
                    i2 = i2 + 1;
                    block = 11; continue;
                case 13:
                    return o0;
            }
        }
    }

    /** clearAutoSizeConfiguration()V */
    public static void clearAutoSizeConfiguration(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = i0;
        i1 = -1082130432;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx = Float.intBitsToFloat(i1);
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx = Float.intBitsToFloat(i1);
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx = Float.intBitsToFloat(i1);
        o1 = new int[i0];
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx = o1;
        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i0;
        return;
    }

    /** findLargestTextSizeWhichFits(Landroid/graphics/RectF;)I */
    public static int findLargestTextSizeWhichFits(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i1 = 1;
                    i0 = i0 - i1;
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i1 > i0) { block = 6; continue; }
                case 3:
                    i2 = i1 + i0;
                    i2 = i2 / 2;
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
                    i3 = ((int[]) o3)[i2];
                    i3 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).suggestedSizeFitsInSpace(i3, arg1);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i2 = i2 + 1;
                    i4 = i2;
                    i2 = i1;
                    i1 = i4;
                    block = 2; continue;
                case 5:
                    i2 = i2 + -1;
                    i0 = i2;
                    block = 2; continue;
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
                    iA1 = ((int[]) arg1)[i2];
                    return iA1;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "No available text sizes to choose from.";
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** getTextViewMethod(Ljava/lang/String;)Ljava/lang/reflect/Method; */
    public static Object getTextViewMethod(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache;
                        o1 = ((api.java.util.concurrent.ConcurrentHashMap) o1).get(arg1);
                        o1 = bridge.Runtime.cast(o1, api.java.lang.reflect.Method.class);
                        if (o1 != null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        o1 = api.android.widget.TextView.class;
                        o1 = ((api.java.lang.Class) o1).getDeclaredMethod(arg1, o0);
                        if (o1 == null) { block = 6; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        i2 = 1;
                        ((api.java.lang.reflect.AccessibleObject) o1).setAccessible(i2);
                        o2 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.sTextViewMethodByNameCache;
                        ((api.java.util.concurrent.ConcurrentHashMap) o2).put(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = caughtError;
                    block = 7; continue;
                case 6:
                    return o1;
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Failed to retrieve TextView#";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = "() method";
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = "ACTVAutoSizeHelper";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o2, arg1, o1);
                    return o0;
            }
        }
    }

    /** invokeAndReturnWithDefault(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invokeAndReturnWithDefault(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod(arg2);
                        i1 = 0;
                        o1 = null;
                        arg3 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 6; continue;
                case 2:
                    arg1 = caughtError;
                    block = 4; continue;
                case 3:
                    arg1 = caughtError;
                    block = 5; continue;
                case 4:
                    throw (Throwable) arg1;
                case 5:
                    o0 = "ACTVAutoSizeHelper";
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Failed to invoke TextView#";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = "() method";
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o0, arg2, arg1);
                case 6:
                    return arg3;
            }
        }
    }

    /** setRawTextSize(F)V */
    public static void setRawTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o0 = ((api.android.widget.TextView) o0).getPaint();
                    i0 = Float.floatToRawIntBits(((api.android.graphics.Paint) o0).getTextSize());
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o0 = ((api.android.widget.TextView) o0).getPaint();
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    bits1 = ((api.android.view.View) oA1).isInLayout();
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o0 = ((api.android.widget.TextView) o0).getLayout();
                    if (o0 == null) { block = 11; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i0;
                case 3:
                    try {
                        o0 = "nullLayouts";
                        o0 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.getTextViewMethod(o0);
                        if (o0 == null) { block = 7; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                        i2 = 0;
                        o2 = null;
                        ((api.java.lang.reflect.Method) o0).invoke(o1, o2);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    block = 7; continue;
                case 6:
                    o0 = caughtError;
                    o1 = "ACTVAutoSizeHelper";
                    o2 = "Failed to invoke TextView#nullLayouts() method";
                    api.io.sentry.android.core.SentryLogcatAdapter.g(o1, o2, o0);
                case 7:
                    if (bits1 != 0) { block = 9; continue; }
                case 8:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    ((api.android.view.View) oA1).requestLayout();
                    block = 10; continue;
                case 9:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    ((api.android.view.View) oA1).forceLayout();
                case 10:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    ((api.android.view.View) oA1).invalidate();
                case 11:
                    return;
            }
        }
    }

    /** setupAutoSizeText()Z */
    public static int setupAutoSizeText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 9; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType;
                    i2 = 1;
                    if (i0 != i2) { block = 9; continue; }
                case 2:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
                    i0 = java.lang.reflect.Array.getLength(o0);
                    if (i0 != 0) { block = 8; continue; }
                case 4:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx);
                    i3 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i3));
                    i3 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i3));
                    l3 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l3 = Double.doubleToRawLongBits(api.java.lang.Math.floor(Double.longBitsToDouble(l3)));
                    i0 = (int) Double.longBitsToDouble(l3);
                    i0 = i0 + i2;
                    o3 = new int[i0];
                case 5:
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    i4 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx);
                    i5 = Float.floatToRawIntBits((float) i1);
                    i6 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i5));
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    ((int[]) o3)[i1] = i4;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).cleanupAutoSizePresetSizes(o3);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx = o0;
                case 8:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i2;
                    block = 10; continue;
                case 9:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i1;
                case 10:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText;
                    return i0;
            }
        }
    }

    /** setupAutoSizeUniformPresetSizes(Landroid/content/res/TypedArray;)V */
    public static void setupAutoSizeUniformPresetSizes(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.content.res.TypedArray) arg1).length();
                    o1 = new int[i0];
                    if (i0 <= 0) { block = 5; continue; }
                case 1:
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i0) { block = 4; continue; }
                case 3:
                    i3 = -1;
                    i3 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i2, i3);
                    ((int[]) o1)[i2] = i3;
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).cleanupAutoSizePresetSizes(o1);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx = arg1;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeUniformPresetSizesConfiguration();
                case 5:
                    return;
            }
        }
    }

    /** setupAutoSizeUniformPresetSizesConfiguration()Z */
    public static int setupAutoSizeUniformPresetSizesConfiguration(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    i4 = i3;
                    block = 3; continue;
                case 2:
                    i4 = i2;
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues = i4;
                    if (i4 == 0) { block = 5; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = i3;
                    i2 = ((int[]) o0)[i2];
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx = Float.intBitsToFloat(i2);
                    i1 = i1 - i3;
                    i0 = ((int[]) o0)[i1];
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx = Float.intBitsToFloat(i0);
                    i0 = -1082130432;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx = Float.intBitsToFloat(i0);
                case 5:
                    return i4;
            }
        }
    }

    /** suggestedSizeFitsInSpace(ILandroid/graphics/RectF;)Z */
    public static int suggestedSizeFitsInSpace(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o0 = ((api.android.widget.TextView) o0).getText();
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o1 = ((api.android.widget.TextView) o1).getTransformationMethod();
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o1 = ((api.android.text.method.TransformationMethod) o1).getTransformation(o0, o2);
                    if (o1 == null) { block = 3; continue; }
                case 2:
                    o0 = o1;
                case 3:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i1 = ((api.android.widget.TextView) o1).getMaxLines();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).initTempTextPaint(arg1);
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o2 = "getLayoutAlignment";
                    o3 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    oA1 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.invokeAndReturnWithDefault(oA1, o2, o3);
                    oA1 = bridge.Runtime.cast(oA1, api.android.text.Layout$Alignment.class);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).right);
                    i2 = api.java.lang.Math.round(Float.intBitsToFloat(i2));
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).createLayout(o0, oA1, i2, i1);
                    i2 = -1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i1 == i2) { block = 7; continue; }
                case 4:
                    i2 = ((api.android.text.StaticLayout) oA1).getLineCount();
                    if (i2 > i1) { block = 6; continue; }
                case 5:
                    i1 = ((api.android.text.StaticLayout) oA1).getLineCount();
                    i1 = i1 - i4;
                    i1 = ((api.android.text.Layout) oA1).getLineEnd(i1);
                    i0 = ((api.java.lang.CharSequence) o0).length();
                    if (i1 == i0) { block = 7; continue; }
                case 6:
                    return i3;
                case 7:
                    arg1 = ((api.android.text.Layout) oA1).getHeight();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    iA2 = Float.floatToRawIntBits(((api.android.graphics.RectF) arg2).bottom);
                    arg1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg1), Float.intBitsToFloat(iA2));
                    if (arg1 <= 0) { block = 9; continue; }
                case 8:
                    return i3;
                case 9:
                    return i4;
            }
        }
    }

    /** supportsAutoSizeText()Z */
    public static int supportsAutoSizeText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
        i0 = (o0 instanceof api.androidx.appcompat.widget.AppCompatEditText ? 1 : 0);
        i0 = i0 ^ 1;
        return i0;
    }

    /** validateAndSetAutoSizeTextTypeUniformConfiguration(FFF)V */
    public static void validateAndSetAutoSizeTextTypeUniformConfiguration(Object self, float arg1, float arg2, float arg3) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, oA1 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    o2 = "px) is less or equal to (0px)";
                    if (i1 <= 0) { block = 6; continue; }
                case 1:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (i1 <= 0) { block = 5; continue; }
                case 2:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits3), Float.intBitsToFloat(i0));
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = i0;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx = Float.intBitsToFloat(bits1);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx = Float.intBitsToFloat(bits2);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx = Float.intBitsToFloat(bits3);
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues = bits1;
                    return;
                case 4:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    oA2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA2).$init();
                    o0 = "The auto-size step granularity (";
                    ((api.java.lang.StringBuilder) oA2).append(o0);
                    ((api.java.lang.StringBuilder) oA2).append(Float.intBitsToFloat(bits3));
                    ((api.java.lang.StringBuilder) oA2).append(o2);
                    oA2 = ((api.java.lang.StringBuilder) oA2).$toString();
                    ((api.java.lang.IllegalArgumentException) oA1).$init(oA2);
                    throw (Throwable) oA1;
                case 5:
                    oA3 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Maximum auto-size text size (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits2));
                    oA2 = "px) is less or equal to minimum auto-size text size (";
                    ((api.java.lang.StringBuilder) o0).append(oA2);
                    ((api.java.lang.StringBuilder) o0).append(Float.intBitsToFloat(bits1));
                    oA1 = "px)";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA3).$init(oA1);
                    throw (Throwable) oA3;
                case 6:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    oA3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA3).$init();
                    o0 = "Minimum auto-size text size (";
                    ((api.java.lang.StringBuilder) oA3).append(o0);
                    ((api.java.lang.StringBuilder) oA3).append(Float.intBitsToFloat(bits1));
                    ((api.java.lang.StringBuilder) oA3).append(o2);
                    oA1 = ((api.java.lang.StringBuilder) oA3).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(oA1);
                    throw (Throwable) oA2;
            }
        }
    }

    /** autoSizeText()V */
    public static void autoSizeText(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).isAutoSizeEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText;
                    if (i0 == 0) { block = 20; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredHeight();
                    if (i0 <= 0) { block = 19; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    if (i0 > 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mImpl;
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Impl) o0).isHorizontallyScrollable(o1);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i0 = 0x100000;
                    block = 9; continue;
                case 8:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i0 = ((api.android.view.View) o0).getMeasuredWidth();
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i1 = ((api.android.widget.TextView) o1).getTotalPaddingLeft();
                    i0 = i0 - i1;
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i1 = ((api.android.widget.TextView) o1).getTotalPaddingRight();
                    i0 = i0 - i1;
                case 9:
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i1 = ((api.android.view.View) o1).getHeight();
                    o2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i2 = ((api.android.widget.TextView) o2).getCompoundPaddingBottom();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    i2 = ((api.android.widget.TextView) o2).getCompoundPaddingTop();
                    i1 = i1 - i2;
                    if (i0 <= 0) { block = 19; continue; }
                case 10:
                    if (i1 > 0) { block = 12; continue; }
                case 11:
                    block = 19; continue;
                case 12:
                    o2 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper.TEMP_RECTF;
                    bridge.Runtime.lock(o2);
                case 13:
                    try {
                        ((api.android.graphics.RectF) o2).setEmpty();
                        i0 = Float.floatToRawIntBits((float) i0);
                        ((api.android.graphics.RectF) o2).right = Float.intBitsToFloat(i0);
                        i0 = Float.floatToRawIntBits((float) i1);
                        ((api.android.graphics.RectF) o2).bottom = Float.intBitsToFloat(i0);
                        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).findLargestTextSizeWhichFits(o2);
                        i0 = Float.floatToRawIntBits((float) i0);
                        o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                        i1 = Float.floatToRawIntBits(((api.android.widget.TextView) o1).getTextSize());
                        i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                        if (i1 == 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 14:
                    try {
                        i1 = 0;
                        o1 = null;
                        ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setTextSizeInternal(i1, Float.intBitsToFloat(i0));
                        block = 16; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 15:
                    try {
                        o0 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 16:
                    try {
                        bridge.Runtime.unlock(o2);
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 15; continue;
                    }
                case 18:
                    throw (Throwable) o0;
                case 19:
                    return;
                case 20:
                    i0 = 1;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mNeedsAutoSizeText = i0;
                    return;
            }
        }
    }

    /** createLayout(Ljava/lang/CharSequence;Landroid/text/Layout$Alignment;II)Landroid/text/StaticLayout; */
    public static Object createLayout(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0, i3 = 0;
        o4 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
        o5 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTempTextPaint;
        o6 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mImpl;
        o0 = arg1;
        o1 = arg2;
        i2 = arg3;
        i3 = arg4;
        arg1 = api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper$Api23Impl.createStaticLayoutForMeasuring(o0, o1, i2, i3, o4, o5, o6);
        return arg1;
    }

    /** getAutoSizeMaxTextSize()I */
    public static int getAutoSizeMaxTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMaxTextSizeInPx);
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        return i0;
    }

    /** getAutoSizeMinTextSize()I */
    public static int getAutoSizeMinTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeMinTextSizeInPx);
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        return i0;
    }

    /** getAutoSizeStepGranularity()I */
    public static int getAutoSizeStepGranularity(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeStepGranularityInPx);
        i0 = api.java.lang.Math.round(Float.intBitsToFloat(i0));
        return i0;
    }

    /** getAutoSizeTextAvailableSizes()[I */
    public static Object getAutoSizeTextAvailableSizes(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx;
        return o0;
    }

    /** getAutoSizeTextType()I */
    public static int getAutoSizeTextType(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType;
        return i0;
    }

    /** initTempTextPaint(I)V */
    public static void initTempTextPaint(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTempTextPaint;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.text.TextPaint.$allocate();
                    ((api.android.text.TextPaint) o0).$init();
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTempTextPaint = o0;
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Paint) o0).reset();
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTempTextPaint;
                    o1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o1 = ((api.android.widget.TextView) o1).getPaint();
                    ((api.android.text.TextPaint) o0).set(o1);
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTempTextPaint;
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(arg1));
                    return;
            }
        }
    }

    /** isAutoSizeEnabled()Z */
    public static int isAutoSizeEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return i0;
            }
        }
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    o1 = api.androidx.appcompat.R$styleable.AppCompatTextView;
                    i2 = 0;
                    o2 = null;
                    o0 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1, arg2, i2);
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mTextView;
                    o4 = ((api.android.view.View) o3).getContext();
                    o5 = api.androidx.appcompat.R$styleable.AppCompatTextView;
                    i9 = 0;
                    o9 = null;
                    o6 = arg1;
                    o7 = o0;
                    i8 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o3, o4, o5, o6, o7, i8, i9);
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeTextType;
                    iA1 = ((api.android.content.res.TypedArray) o0).hasValue(iA1);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeTextType;
                    iA1 = ((api.android.content.res.TypedArray) o0).getInt(iA1, i2);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = iA1;
                case 2:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeStepGranularity;
                    iA1 = ((api.android.content.res.TypedArray) o0).hasValue(iA1);
                    arg2 = -1082130432;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeStepGranularity;
                    iA1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(iA1, Float.intBitsToFloat(arg2)));
                    block = 5; continue;
                case 4:
                    iA1 = arg2;
                case 5:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMinTextSize;
                    i1 = ((api.android.content.res.TypedArray) o0).hasValue(i1);
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    i1 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMinTextSize;
                    i1 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i1, Float.intBitsToFloat(arg2)));
                    block = 8; continue;
                case 7:
                    i1 = arg2;
                case 8:
                    i3 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMaxTextSize;
                    i3 = ((api.android.content.res.TypedArray) o0).hasValue(i3);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    i3 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizeMaxTextSize;
                    i3 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) o0).getDimension(i3, Float.intBitsToFloat(arg2)));
                    block = 11; continue;
                case 10:
                    i3 = arg2;
                case 11:
                    i4 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizePresetSizes;
                    i4 = ((api.android.content.res.TypedArray) o0).hasValue(i4);
                    if (i4 == 0) { block = 14; continue; }
                case 12:
                    i4 = api.androidx.appcompat.R$styleable.AppCompatTextView_autoSizePresetSizes;
                    i4 = ((api.android.content.res.TypedArray) o0).getResourceId(i4, i2);
                    if (i4 <= 0) { block = 14; continue; }
                case 13:
                    o5 = ((api.android.content.res.TypedArray) o0).getResources();
                    o4 = ((api.android.content.res.Resources) o5).obtainTypedArray(i4);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeUniformPresetSizes(o4);
                    ((api.android.content.res.TypedArray) o4).recycle();
                case 14:
                    ((api.android.content.res.TypedArray) o0).recycle();
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    if (i0 == 0) { block = 25; continue; }
                case 15:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType;
                    i2 = 1;
                    if (i0 != i2) { block = 26; continue; }
                case 16:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues;
                    if (i0 != 0) { block = 24; continue; }
                case 17:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(arg2));
                    i4 = 2;
                    if (i2 != 0) { block = 19; continue; }
                case 18:
                    i1 = 0x41400000;
                    i1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i4, Float.intBitsToFloat(i1), o0));
                case 19:
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i3), Float.intBitsToFloat(arg2));
                    if (i2 != 0) { block = 21; continue; }
                case 20:
                    i2 = 0x42e00000;
                    i3 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i4, Float.intBitsToFloat(i2), o0));
                case 21:
                    arg2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA1), Float.intBitsToFloat(arg2));
                    if (arg2 != 0) { block = 23; continue; }
                case 22:
                    iA1 = 0x3f800000;
                case 23:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).validateAndSetAutoSizeTextTypeUniformConfiguration(Float.intBitsToFloat(i1), Float.intBitsToFloat(i3), Float.intBitsToFloat(iA1));
                case 24:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeText();
                    block = 26; continue;
                case 25:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextType = i2;
                case 26:
                    return;
            }
        }
    }

    /** setAutoSizeTextTypeUniformWithConfiguration(IIII)V */
    public static void setAutoSizeTextTypeUniformWithConfiguration(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    o0 = ((api.android.content.Context) o0).getResources();
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg4, Float.intBitsToFloat(arg1), o0));
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg2 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg4, Float.intBitsToFloat(arg2), o0));
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg3 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg4, Float.intBitsToFloat(arg3), o0));
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).validateAndSetAutoSizeTextTypeUniformConfiguration(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3));
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeText();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).autoSizeText();
                case 3:
                    return;
            }
        }
    }

    /** setAutoSizeTextTypeUniformWithPresetSizes([II)V */
    public static void setAutoSizeTextTypeUniformWithPresetSizes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, oA2 = null;
        int i0 = 0, i1 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 <= 0) { block = 10; continue; }
                case 2:
                    o2 = new int[i0];
                    if (arg2 != 0) { block = 4; continue; }
                case 3:
                    o2 = api.java.util.Arrays.copyOf$4(arg1, i0);
                    block = 7; continue;
                case 4:
                    o3 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    o3 = ((api.android.content.Context) o3).getResources();
                    o3 = ((api.android.content.res.Resources) o3).getDisplayMetrics();
                case 5:
                    if (i1 >= i0) { block = 7; continue; }
                case 6:
                    i4 = ((int[]) arg1)[i1];
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg2, Float.intBitsToFloat(i4), o3));
                    i4 = api.java.lang.Math.round(Float.intBitsToFloat(i4));
                    ((int[]) o2)[i1] = i4;
                    i1 = i1 + 1;
                    block = 5; continue;
                case 7:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).cleanupAutoSizePresetSizes(o2);
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mAutoSizeTextSizesInPx = oA2;
                    arg2 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeUniformPresetSizesConfiguration();
                    if (arg2 == 0) { block = 9; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    oA2 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "None of the preset sizes is valid: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    arg1 = api.java.util.Arrays.$toString$4(arg1);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) oA2).$init(arg1);
                    throw (Throwable) oA2;
                case 10:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mHasPresetAutoSizeValues = i1;
                case 11:
                    iA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeText();
                    if (iA1 == 0) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).autoSizeText();
                case 13:
                    return;
            }
        }
    }

    /** setAutoSizeTextTypeWithDefaults(I)V */
    public static void setAutoSizeTextTypeWithDefaults(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).supportsAutoSizeText();
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    if (arg1 == 0) { block = 6; continue; }
                case 2:
                    i0 = 1;
                    if (arg1 != i0) { block = 5; continue; }
                case 3:
                    oA1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    oA1 = ((api.android.content.Context) oA1).getResources();
                    oA1 = ((api.android.content.res.Resources) oA1).getDisplayMetrics();
                    i0 = 0x41400000;
                    i1 = 2;
                    i0 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i1, Float.intBitsToFloat(i0), oA1));
                    i2 = 0x42e00000;
                    arg1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i1, Float.intBitsToFloat(i2), oA1));
                    i1 = 0x3f800000;
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).validateAndSetAutoSizeTextTypeUniformConfiguration(Float.intBitsToFloat(i0), Float.intBitsToFloat(arg1), Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setupAutoSizeText();
                    if (arg1 == 0) { block = 7; continue; }
                case 4:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).autoSizeText();
                    block = 7; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Unknown auto-size text type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    oA1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(oA1);
                    throw (Throwable) o0;
                case 6:
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).clearAutoSizeConfiguration();
                case 7:
                    return;
            }
        }
    }

    /** setTextSizeInternal(IF)V */
    public static void setTextSizeInternal(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).mContext;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.android.content.res.Resources.getSystem();
                    block = 3; continue;
                case 2:
                    o0 = ((api.android.content.Context) o0).getResources();
                case 3:
                    o0 = ((api.android.content.res.Resources) o0).getDisplayMetrics();
                    arg1 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(arg1, Float.intBitsToFloat(bits2), o0));
                    ((api.androidx.appcompat.widget.AppCompatTextViewAutoSizeHelper) self).setRawTextSize(Float.intBitsToFloat(arg1));
                    return;
            }
        }
    }
}
