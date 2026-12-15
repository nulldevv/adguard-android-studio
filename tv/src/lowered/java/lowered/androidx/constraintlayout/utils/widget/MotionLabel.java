package lowered.androidx.constraintlayout.utils.widget;

/** MotionLabel.java (androidx.constraintlayout.utils.widget.MotionLabel) */
public final class MotionLabel {
    public static final int MONOSPACE = 3;
    public static final int SANS = 1;
    public static final int SERIF = 2;
    public static String TAG;
    public boolean mAutoSize;
    public int mAutoSizeTextType;
    public float mBackgroundPanX;
    public float mBackgroundPanY;
    public float mBaseTextSize;
    public float mDeltaLeft;
    public float mFloatHeight;
    public float mFloatWidth;
    public String mFontFamily;
    public int mGravity;
    /** Landroid/text/Layout; */
    public Object mLayout;
    public boolean mNotBuilt;
    /** Landroid/graphics/Matrix; */
    public Object mOutlinePositionMatrix;
    public int mPaddingBottom;
    public int mPaddingLeft;
    public int mPaddingRight;
    public int mPaddingTop;
    /** Landroid/text/TextPaint; */
    public Object mPaint;
    /** Landroid/graphics/Path; */
    public Object mPath;
    /** Landroid/graphics/RectF; */
    public Object mRect;
    public float mRotate;
    public float mRound;
    public float mRoundPercent;
    public int mStyleIndex;
    /** Landroid/graphics/Paint; */
    public Object mTempPaint;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    public String mText;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mTextBackground;
    /** Landroid/graphics/Bitmap; */
    public Object mTextBackgroundBitmap;
    /** Landroid/graphics/Rect; */
    public Object mTextBounds;
    public int mTextFillColor;
    public int mTextOutlineColor;
    public float mTextOutlineThickness;
    public float mTextPanX;
    public float mTextPanY;
    /** Landroid/graphics/BitmapShader; */
    public Object mTextShader;
    /** Landroid/graphics/Matrix; */
    public Object mTextShaderMatrix;
    public float mTextSize;
    public int mTextureEffect;
    public float mTextureHeight;
    public float mTextureWidth;
    /** Ljava/lang/CharSequence; */
    public Object mTransformed;
    public int mTypefaceIndex;
    public boolean mUseOutline;
    /** Landroid/view/ViewOutlineProvider; */
    public Object mViewOutlineProvider;
    public float mZoom;
    /** Landroid/graphics/Paint; */
    public Object paintCache;
    public float paintTextSize;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        ((api.android.view.View) self).$init(arg1);
        o0 = api.android.text.TextPaint.$allocate();
        ((api.android.text.TextPaint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath = o0;
        i0 = 65535;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(i1);
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(i2);
        i3 = 0x42400000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(i1);
        o3 = "Hello World";
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText = o3;
        i3 = 1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mNotBuilt = i3;
        o4 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o4).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds = o4;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom = i3;
        i3 = 0x800033;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mGravity = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSizeTextType = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i1);
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintCache = o1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate = Float.intBitsToFloat(i2);
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        ((api.android.view.View) self).$init(arg1, arg2);
        o0 = api.android.text.TextPaint.$allocate();
        ((api.android.text.TextPaint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint = o0;
        o0 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath = o0;
        i0 = 65535;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(i1);
        i2 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(i2);
        i3 = 0x42400000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize = Float.intBitsToFloat(i3);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(i1);
        o3 = "Hello World";
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText = o3;
        i3 = 1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mNotBuilt = i3;
        o4 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o4).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds = o4;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom = i3;
        i3 = 0x800033;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mGravity = i3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSizeTextType = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i1);
        o1 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o1).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintCache = o1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect = i0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.android.view.View) self).$init(arg1, arg2, arg3);
        oA3 = api.android.text.TextPaint.$allocate();
        ((api.android.text.TextPaint) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint = oA3;
        oA3 = api.android.graphics.Path.$allocate();
        ((api.android.graphics.Path) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath = oA3;
        arg3 = 65535;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = arg3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor = arg3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = arg3;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(i0);
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(i1);
        i2 = 0x42400000;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize = Float.intBitsToFloat(i2);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(i0);
        o2 = "Hello World";
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText = o2;
        i2 = 1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mNotBuilt = i2;
        o3 = api.android.graphics.Rect.$allocate();
        ((api.android.graphics.Rect) o3).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds = o3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft = i2;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight = i2;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop = i2;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom = i2;
        i2 = 0x800033;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mGravity = i2;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSizeTextType = arg3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize = arg3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i0);
        o0 = api.android.graphics.Paint.$allocate();
        ((api.android.graphics.Paint) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintCache = o0;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect = arg3;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).init(arg1, arg2);
        return;
    }

    /** access$000(Landroidx/constraintlayout/utils/widget/MotionLabel;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) arg1).mRoundPercent);
        return Float.intBitsToFloat(iA0);
    }

    /** access$100(Landroidx/constraintlayout/utils/widget/MotionLabel;)F */
    public static float access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) arg1).mRound);
        return Float.intBitsToFloat(iA0);
    }

    /** adjustTexture(FFFF)V */
    public static void adjustTexture(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth = Float.intBitsToFloat(bits3);
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight = Float.intBitsToFloat(bits4);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
                    return;
            }
        }
    }

    /** getHorizontalOffset()F */
    public static float getHorizontalOffset(Object self) throws Throwable {
        Object o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0x3f800000;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                case 3:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    i4 = 0;
                    o4 = null;
                    i5 = ((api.java.lang.String) o3).length();
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Paint) o2).measureText(o3, i4, i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.android.view.View) self).getMeasuredWidth();
                    i2 = Float.floatToRawIntBits((float) i2);
                    block = 6; continue;
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth);
                case 6:
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i0));
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i0));
                    i0 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i2);
            }
        }
    }

    /** getVerticalOffset()F */
    public static float getVerticalOffset(Object self) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0x3f800000;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                case 3:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o2 = ((api.android.graphics.Paint) o2).getFontMetrics();
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    i3 = ((api.android.view.View) self).getMeasuredHeight();
                    i3 = Float.floatToRawIntBits((float) i3);
                    block = 6; continue;
                case 5:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight);
                case 6:
                    i4 = ((api.android.view.View) self).getPaddingTop();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = ((api.android.view.View) self).getPaddingBottom();
                    i4 = Float.floatToRawIntBits((float) i4);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o2).descent);
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Paint$FontMetrics) o2).ascent);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i2));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i0));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i1));
                    i1 = 0x40000000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i1));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i0));
                    return Float.intBitsToFloat(i3);
            }
        }
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setUpTheme(arg1, arg2);
                    if (arg2 == null) { block = 51; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    if (i1 >= iA2) { block = 50; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_text;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    o2 = ((api.android.content.res.TypedArray) arg1).getText(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setText(o2);
                    block = 49; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_fontFamily;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    o2 = ((api.android.content.res.TypedArray) arg1).getString(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFontFamily = o2;
                    block = 49; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_scaleFromTextSize;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i3 = (int) Float.intBitsToFloat(i3);
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i2, i3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_textSize;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i3 = (int) Float.intBitsToFloat(i3);
                    i2 = ((api.android.content.res.TypedArray) arg1).getDimensionPixelSize(i2, i3);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_textStyle;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mStyleIndex;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mStyleIndex = i2;
                    block = 49; continue;
                case 13:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_typeface;
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTypefaceIndex;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTypefaceIndex = i2;
                    block = 49; continue;
                case 15:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_textColor;
                    if (i2 != i3) { block = 17; continue; }
                case 16:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor;
                    i2 = ((api.android.content.res.TypedArray) arg1).getColor(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = i2;
                    block = 49; continue;
                case 17:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_borderRound;
                    if (i2 != i3) { block = 19; continue; }
                case 18:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setRound(Float.intBitsToFloat(i2));
                    block = 49; continue;
                case 19:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_borderRoundPercent;
                    if (i2 != i3) { block = 21; continue; }
                case 20:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setRoundPercent(Float.intBitsToFloat(i2));
                    block = 49; continue;
                case 21:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_gravity;
                    if (i2 != i3) { block = 23; continue; }
                case 22:
                    i3 = -1;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setGravity(i2);
                    block = 49; continue;
                case 23:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_android_autoSizeTextType;
                    if (i2 != i3) { block = 25; continue; }
                case 24:
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i0);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSizeTextType = i2;
                    block = 49; continue;
                case 25:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textOutlineColor;
                    i4 = 1;
                    if (i2 != i3) { block = 27; continue; }
                case 26:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor = i2;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i4;
                    block = 49; continue;
                case 27:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textOutlineThickness;
                    if (i2 != i3) { block = 29; continue; }
                case 28:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i4;
                    block = 49; continue;
                case 29:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textBackground;
                    if (i2 != i3) { block = 31; continue; }
                case 30:
                    o2 = ((api.android.content.res.TypedArray) arg1).getDrawable(i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground = o2;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i4;
                    block = 49; continue;
                case 31:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textBackgroundPanX;
                    if (i2 != i3) { block = 33; continue; }
                case 32:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 33:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textBackgroundPanY;
                    if (i2 != i3) { block = 35; continue; }
                case 34:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 35:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textPanX;
                    if (i2 != i3) { block = 37; continue; }
                case 36:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 37:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textPanY;
                    if (i2 != i3) { block = 39; continue; }
                case 38:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 39:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textBackgroundRotate;
                    if (i2 != i3) { block = 41; continue; }
                case 40:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 41:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textBackgroundZoom;
                    if (i2 != i3) { block = 43; continue; }
                case 42:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 43:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textureHeight;
                    if (i2 != i3) { block = 45; continue; }
                case 44:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 45:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textureWidth;
                    if (i2 != i3) { block = 47; continue; }
                case 46:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth = Float.intBitsToFloat(i2);
                    block = 49; continue;
                case 47:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.MotionLabel_textureEffect;
                    if (i2 != i3) { block = 49; continue; }
                case 48:
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect;
                    i2 = ((api.android.content.res.TypedArray) arg1).getInt(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect = i2;
                case 49:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 50:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                case 51:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setupTexture();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setupPath();
                    return;
            }
        }
    }

    /** setTypefaceFromAttrs(Ljava/lang/String;II)V */
    public static void setTypefaceFromAttrs(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o2 = null, oA2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = api.android.graphics.Typeface.create$2(arg1, arg3);
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setTypeface(arg1);
                    return;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    i0 = 2;
                    i1 = 1;
                    if (arg2 == i1) { block = 10; continue; }
                case 5:
                    if (arg2 == i0) { block = 9; continue; }
                case 6:
                    i2 = 3;
                    if (arg2 == i2) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    arg1 = api.android.graphics.Typeface.MONOSPACE;
                    block = 11; continue;
                case 9:
                    arg1 = api.android.graphics.Typeface.SERIF;
                    block = 11; continue;
                case 10:
                    arg1 = api.android.graphics.Typeface.SANS_SERIF;
                case 11:
                    arg2 = 0;
                    oA2 = null;
                    i2 = 0;
                    o2 = null;
                    if (arg3 <= 0) { block = 24; continue; }
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    arg1 = api.android.graphics.Typeface.defaultFromStyle(arg3);
                    block = 15; continue;
                case 14:
                    arg1 = api.android.graphics.Typeface.create(arg1, arg3);
                case 15:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setTypeface(arg1);
                    if (arg1 == null) { block = 17; continue; }
                case 16:
                    iA1 = ((api.android.graphics.Typeface) arg1).getStyle();
                    block = 18; continue;
                case 17:
                    iA1 = i2;
                case 18:
                    iA1 = ~iA1;
                    iA1 = iA1 & arg3;
                    oA3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = iA1 & 1;
                    if (i3 == 0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = i2;
                case 21:
                    ((api.android.graphics.Paint) oA3).setFakeBoldText(i1);
                    oA3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    iA1 = iA1 & i0;
                    if (iA1 == 0) { block = 23; continue; }
                case 22:
                    arg2 = -1098907648;
                case 23:
                    ((api.android.graphics.Paint) oA3).setTextSkewX(Float.intBitsToFloat(arg2));
                    block = 25; continue;
                case 24:
                    oA3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) oA3).setFakeBoldText(i2);
                    oA3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) oA3).setTextSkewX(Float.intBitsToFloat(arg2));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setTypeface(arg1);
                case 25:
                    return;
            }
        }
    }

    /** setUpTheme(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void setUpTheme(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA2 = 0;
        arg2 = api.android.util.TypedValue.$allocate();
        ((api.android.util.TypedValue) arg2).$init();
        arg1 = ((api.android.content.Context) arg1).getTheme();
        i0 = api.androidx.appcompat.R$attr.colorPrimary;
        i1 = 1;
        ((api.android.content.res.Resources$Theme) arg1).resolveAttribute(i0, arg2, i1);
        arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        iA2 = ((api.android.util.TypedValue) arg2).data;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = iA2;
        ((api.android.graphics.Paint) arg1).setColor(iA2);
        return;
    }

    /** setupTexture()V */
    public static void setupTexture(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    if (o0 == null) { block = 17; continue; }
                case 1:
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix = o0;
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).getIntrinsicWidth();
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).getIntrinsicHeight();
                    i2 = 128;
                    if (i0 > 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.android.view.View) self).getWidth();
                    if (i0 != 0) { block = 6; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    i0 = i2;
                    block = 6; continue;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i0 = (int) Float.intBitsToFloat(i0);
                case 6:
                    if (i1 > 0) { block = 12; continue; }
                case 7:
                    i1 = ((api.android.view.View) self).getHeight();
                    if (i1 != 0) { block = 12; continue; }
                case 8:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i2 = (int) Float.intBitsToFloat(i1);
                case 11:
                    i1 = i2;
                case 12:
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    i0 = i0 / 2;
                    i1 = i1 / 2;
                case 14:
                    o2 = api.android.graphics.Bitmap$Config.ARGB_8888;
                    o0 = api.android.graphics.Bitmap.createBitmap(i0, i1, o2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap = o0;
                    o0 = api.android.graphics.Canvas.$allocate();
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap;
                    ((api.android.graphics.Canvas) o0).$init(o1);
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    i2 = ((api.android.graphics.Canvas) o0).getWidth();
                    i3 = ((api.android.graphics.Canvas) o0).getHeight();
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.drawable.Drawable) o1).setBounds(i4, i4, i2, i3);
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    i2 = 1;
                    ((api.android.graphics.drawable.Drawable) o1).setFilterBitmap(i2);
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackground;
                    ((api.android.graphics.drawable.Drawable) o1).draw(o0);
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureEffect;
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap;
                    i1 = 4;
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).blur(o0, i1);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap = o0;
                case 16:
                    o0 = api.android.graphics.BitmapShader.$allocate();
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap;
                    o2 = api.android.graphics.Shader$TileMode.REPEAT;
                    ((api.android.graphics.BitmapShader) o0).$init(o1, o2, o2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShader = o0;
                case 17:
                    return;
            }
        }
    }

    /** updateShaderMatrix()V */
    public static void updateShaderMatrix(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX);
                case 3:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY);
                case 6:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i3 = 0x3f800000;
                    block = 9; continue;
                case 8:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom);
                case 9:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate);
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate);
                case 12:
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    ((api.android.graphics.Matrix) o4).reset();
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap;
                    i4 = ((api.android.graphics.Bitmap) o4).getWidth();
                    i4 = Float.floatToRawIntBits((float) i4);
                    o5 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBackgroundBitmap;
                    i5 = ((api.android.graphics.Bitmap) o5).getHeight();
                    i5 = Float.floatToRawIntBits((float) i5);
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i6 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i6));
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth);
                    block = 15; continue;
                case 14:
                    i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                case 15:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i7 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i7));
                    if (i7 == 0) { block = 17; continue; }
                case 16:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight);
                    block = 18; continue;
                case 17:
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                case 18:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i7));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i6));
                    i8 = bridge.Runtime.cmpg(Float.intBitsToFloat(i8), Float.intBitsToFloat(i9));
                    if (i8 >= 0) { block = 20; continue; }
                case 19:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i4));
                    block = 21; continue;
                case 20:
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i5));
                case 21:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i8));
                    o8 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    ((api.android.graphics.Matrix) o8).postScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i3));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(i4));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i9 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i9));
                    i10 = 0x40000000;
                    if (i9 != 0) { block = 23; continue; }
                case 22:
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i10));
                case 23:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i9 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i9));
                    if (i9 != 0) { block = 25; continue; }
                case 24:
                    i8 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i10));
                case 25:
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i8));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i6));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i4));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i5));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i7));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    ((api.android.graphics.Matrix) o3).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) / Float.intBitsToFloat(i10));
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i10));
                    ((api.android.graphics.Matrix) o0).postRotate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShader;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShaderMatrix;
                    ((api.android.graphics.Shader) o0).setLocalMatrix(o1);
                    return;
            }
        }
    }

    /** blur(Landroid/graphics/Bitmap;I)Landroid/graphics/Bitmap; */
    public static Object blur(Object self, Object arg1, int arg2) throws Throwable {
        Object o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.java.lang.System.nanoTime();
                    i0 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i1 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i0 = i0 / 2;
                    i1 = i1 / 2;
                    i2 = 1;
                    arg1 = api.android.graphics.Bitmap.createScaledBitmap(arg1, i0, i1, i2);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= arg2) { block = 6; continue; }
                case 2:
                    i4 = 32;
                    if (i0 < i4) { block = 6; continue; }
                case 3:
                    if (i1 >= i4) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = i0 / 2;
                    i1 = i1 / 2;
                    arg1 = api.android.graphics.Bitmap.createScaledBitmap(arg1, i0, i1, i2);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    return arg1;
            }
        }
    }

    /** buildShape(F)V */
    public static void buildShape(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o7 = null, o8 = null, o9 = null, oA1 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline;
                    i1 = 0x3f800000;
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    ((api.android.graphics.Path) o0).reset();
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    i5 = ((api.java.lang.String) o3).length();
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds;
                    i9 = 0;
                    o9 = null;
                    ((api.android.graphics.Paint) o0).getTextBounds(o3, i9, i5, o2);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i7 = 0;
                    o7 = null;
                    o8 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    ((api.android.graphics.Paint) o2).getTextPath(o3, i4, i5, Float.intBitsToFloat(i6), Float.intBitsToFloat(i7), o8);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.androidx.constraintlayout.utils.widget.MotionLabel.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getLoc();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = " scale ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(bits1));
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o0, o1);
                    o0 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o0).$init();
                    ((api.android.graphics.Matrix) o0).postScale(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    ((api.android.graphics.Path) oA1).transform(o0);
                case 5:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds;
                    i0 = ((api.android.graphics.Rect) oA1).right;
                    i0 = i0 + -1;
                    ((api.android.graphics.Rect) oA1).right = i0;
                    i0 = ((api.android.graphics.Rect) oA1).left;
                    i0 = i0 + 1;
                    ((api.android.graphics.Rect) oA1).left = i0;
                    i0 = ((api.android.graphics.Rect) oA1).bottom;
                    i0 = i0 + 1;
                    ((api.android.graphics.Rect) oA1).bottom = i0;
                    i0 = ((api.android.graphics.Rect) oA1).top;
                    i0 = i0 + -1;
                    ((api.android.graphics.Rect) oA1).top = i0;
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    i0 = ((api.android.view.View) self).getHeight();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) oA1).bottom = Float.intBitsToFloat(i0);
                    i0 = ((api.android.view.View) self).getWidth();
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((api.android.graphics.RectF) oA1).right = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mNotBuilt = i9;
                    return;
            }
        }
    }

    /** getRound()F */
    public static float getRound(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound);
        return Float.intBitsToFloat(i0);
    }

    /** getRoundPercent()F */
    public static float getRoundPercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent);
        return Float.intBitsToFloat(i0);
    }

    /** getScaleFromTextSize()F */
    public static float getScaleFromTextSize(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
        return Float.intBitsToFloat(i0);
    }

    /** getTextBackgroundPanX()F */
    public static float getTextBackgroundPanX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX);
        return Float.intBitsToFloat(i0);
    }

    /** getTextBackgroundPanY()F */
    public static float getTextBackgroundPanY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY);
        return Float.intBitsToFloat(i0);
    }

    /** getTextBackgroundRotate()F */
    public static float getTextBackgroundRotate(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate);
        return Float.intBitsToFloat(i0);
    }

    /** getTextBackgroundZoom()F */
    public static float getTextBackgroundZoom(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom);
        return Float.intBitsToFloat(i0);
    }

    /** getTextOutlineColor()I */
    public static int getTextOutlineColor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor;
        return i0;
    }

    /** getTextPanX()F */
    public static float getTextPanX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX);
        return Float.intBitsToFloat(i0);
    }

    /** getTextPanY()F */
    public static float getTextPanY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY);
        return Float.intBitsToFloat(i0);
    }

    /** getTextureHeight()F */
    public static float getTextureHeight(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight);
        return Float.intBitsToFloat(i0);
    }

    /** getTextureWidth()F */
    public static float getTextureWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth);
        return Float.intBitsToFloat(i0);
    }

    /** getTypeface()Landroid/graphics/Typeface; */
    public static Object getTypeface(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        o0 = ((api.android.graphics.Paint) o0).getTypeface();
        return o0;
    }

    /** layout(FFFF)V */
    public static void layout(Object self, float arg1, float arg2, float arg3, float arg4) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        int bits3 = Float.floatToRawIntBits(arg3);
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, oA1 = null, oA2 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x3f000000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) + Float.intBitsToFloat(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) - Float.intBitsToFloat(i2));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mDeltaLeft = Float.intBitsToFloat(i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) + Float.intBitsToFloat(i0));
                    i2 = (int) Float.intBitsToFloat(i2);
                    i3 = i2 - i1;
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) + Float.intBitsToFloat(i0));
                    i4 = (int) Float.intBitsToFloat(i4);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(bits2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i5 = i4 - i0;
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) - Float.intBitsToFloat(bits1));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth = Float.intBitsToFloat(i6);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(bits4) - Float.intBitsToFloat(bits2));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight = Float.intBitsToFloat(i7);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).adjustTexture(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    bits1 = ((api.android.view.View) self).getMeasuredHeight();
                    if (bits1 != i5) { block = 4; continue; }
                case 1:
                    bits1 = ((api.android.view.View) self).getMeasuredWidth();
                    if (bits1 == i3) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) self).$parent$layout(i1, i0, i2, i4);
                    block = 5; continue;
                case 4:
                    bits1 = 0x40000000;
                    bits2 = api.android.view.View$MeasureSpec.makeMeasureSpec(i3, bits1);
                    bits1 = api.android.view.View$MeasureSpec.makeMeasureSpec(i5, bits1);
                    ((api.android.view.View) self).measure(bits2, bits1);
                    ((api.android.view.View) self).$parent$layout(i1, i0, i2, i4);
                case 5:
                    bits1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize;
                    if (bits1 == 0) { block = 17; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint = oA1;
                    oA1 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect = oA1;
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    oA2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) oA1).set(oA2);
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    bits1 = Float.floatToRawIntBits(((api.android.graphics.Paint) oA1).getTextSize());
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize = Float.intBitsToFloat(bits1);
                case 8:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth = Float.intBitsToFloat(i6);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight = Float.intBitsToFloat(i7);
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    oA2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    bits3 = ((api.java.lang.String) oA2).length();
                    oA4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    i0 = 0;
                    o0 = null;
                    ((api.android.graphics.Paint) oA1).getTextBounds(oA2, i0, bits3, oA4);
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    bits1 = ((api.android.graphics.Rect) oA1).width();
                    oA2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    bits2 = ((api.android.graphics.Rect) oA2).height();
                    bits2 = Float.floatToRawIntBits((float) bits2);
                    bits3 = 0x3fa66666;
                    bits2 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(bits3));
                    bits3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(bits3));
                    bits3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) - Float.intBitsToFloat(bits3));
                    bits3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(bits3));
                    bits3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    bits3 = Float.floatToRawIntBits((float) bits3);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(bits3));
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) * Float.intBitsToFloat(i7));
                    bits4 = Float.floatToRawIntBits(Float.intBitsToFloat(bits2) * Float.intBitsToFloat(i6));
                    bits3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits3), Float.intBitsToFloat(bits4));
                    if (bits3 <= 0) { block = 10; continue; }
                case 9:
                    oA2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    bits3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i6));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits1));
                    ((api.android.graphics.Paint) oA2).setTextSize(Float.intBitsToFloat(bits3));
                    block = 11; continue;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    bits3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize);
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) * Float.intBitsToFloat(i7));
                    bits3 = Float.floatToRawIntBits(Float.intBitsToFloat(bits3) / Float.intBitsToFloat(bits2));
                    ((api.android.graphics.Paint) oA1).setTextSize(Float.intBitsToFloat(bits3));
                case 11:
                    bits1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline;
                    if (bits1 != 0) { block = 13; continue; }
                case 12:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits1 != 0) { block = 17; continue; }
                case 13:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 15; continue; }
                case 14:
                    bits1 = 0x3f800000;
                    block = 16; continue;
                case 15:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    bits2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(bits2));
                case 16:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).buildShape(Float.intBitsToFloat(bits1));
                case 17:
                    return;
            }
        }
    }

    /** layout(IIII)V */
    public static void layout$2(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o2 = null, o3 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$layout(arg1, arg2, arg3, arg4);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i1 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                case 3:
                    i2 = arg3 - arg1;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth = Float.intBitsToFloat(i2);
                    i2 = arg4 - arg2;
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight = Float.intBitsToFloat(i2);
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize;
                    if (i2 == 0) { block = 13; continue; }
                case 4:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    o2 = api.android.graphics.Paint.$allocate();
                    ((api.android.graphics.Paint) o2).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint = o2;
                    o2 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o2).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect = o2;
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) o2).set(o3);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    i2 = Float.floatToRawIntBits(((api.android.graphics.Paint) o2).getTextSize());
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize = Float.intBitsToFloat(i2);
                case 6:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempPaint;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    i4 = ((api.java.lang.String) o3).length();
                    o5 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    i6 = 0;
                    o6 = null;
                    ((api.android.graphics.Paint) o2).getTextBounds(o3, i6, i4, o5);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    i2 = ((api.android.graphics.Rect) o2).width();
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTempRect;
                    i3 = ((api.android.graphics.Rect) o3).height();
                    i3 = Float.floatToRawIntBits((float) i3);
                    i4 = 0x3fa66666;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i3 = (int) Float.intBitsToFloat(i3);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatWidth);
                    i5 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) - Float.intBitsToFloat(i5));
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFloatHeight);
                    i6 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    i6 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    i6 = Float.floatToRawIntBits((float) i6);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) - Float.intBitsToFloat(i6));
                    if (i0 == 0) { block = 10; continue; }
                case 7:
                    i2 = Float.floatToRawIntBits((float) i2);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits((float) i3);
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i6 = bridge.Runtime.cmpl(Float.intBitsToFloat(i6), Float.intBitsToFloat(i7));
                    if (i6 <= 0) { block = 9; continue; }
                case 8:
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize);
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i4));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i2));
                    ((api.android.graphics.Paint) o3).setTextSize(Float.intBitsToFloat(i5));
                    block = 13; continue;
                case 9:
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintTextSize);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) * Float.intBitsToFloat(i5));
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i3));
                    ((api.android.graphics.Paint) o2).setTextSize(Float.intBitsToFloat(i4));
                    block = 13; continue;
                case 10:
                    i1 = Float.floatToRawIntBits((float) i2);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits((float) i3);
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i4));
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i6));
                    if (i2 <= 0) { block = 12; continue; }
                case 11:
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i1));
                    i1 = i4;
                    block = 13; continue;
                case 12:
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) / Float.intBitsToFloat(i3));
                    i1 = i5;
                case 13:
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline;
                    if (i2 != 0) { block = 15; continue; }
                case 14:
                    if (i0 != 0) { block = 16; continue; }
                case 15:
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    arg4 = Float.floatToRawIntBits((float) arg4);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).adjustTexture(Float.intBitsToFloat(arg1), Float.intBitsToFloat(arg2), Float.intBitsToFloat(arg3), Float.intBitsToFloat(arg4));
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).buildShape(Float.intBitsToFloat(i1));
                case 16:
                    return;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0x3f800000;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i2));
                case 3:
                    ((api.android.view.View) self).$parent$onDraw(arg1);
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline;
                    if (i2 != 0) { block = 6; continue; }
                case 4:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getHorizontalOffset());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getVerticalOffset());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mDeltaLeft);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawText(o2, Float.intBitsToFloat(i3), Float.intBitsToFloat(i1), o0);
                    return;
                case 6:
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mNotBuilt;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).buildShape(Float.intBitsToFloat(i0));
                case 8:
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix = o1;
                case 10:
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline;
                    if (i1 == 0) { block = 17; continue; }
                case 11:
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintCache;
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) o1).set(o2);
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) o1).reset();
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getHorizontalOffset());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    i2 = Float.floatToRawIntBits((float) i2);
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getVerticalOffset());
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i3));
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) o3).postTranslate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i2));
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) o3).preScale(Float.intBitsToFloat(i0), Float.intBitsToFloat(i0));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Path) o0).transform(o3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShader;
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = 1;
                    ((api.android.graphics.Paint) o0).setFilterBitmap(i3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShader;
                    ((api.android.graphics.Paint) o0).setShader(o3);
                    block = 14; continue;
                case 13:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor;
                    ((api.android.graphics.Paint) o0).setColor(i3);
                case 14:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o3 = api.android.graphics.Paint$Style.FILL;
                    ((api.android.graphics.Paint) o0).setStyle(o3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness);
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i3));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextShader;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = 0;
                    o3 = null;
                    ((api.android.graphics.Paint) o0).setShader(o3);
                case 16:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor;
                    ((api.android.graphics.Paint) o0).setColor(i3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o3 = api.android.graphics.Paint$Style.STROKE;
                    ((api.android.graphics.Paint) o0).setStyle(o3);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness);
                    ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i3));
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o0, o3);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) arg1).reset();
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                    ((api.android.graphics.Matrix) arg1).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Path) arg1).transform(o0);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).paintCache;
                    ((api.android.graphics.Paint) arg1).set(o0);
                    block = 18; continue;
                case 17:
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    i0 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getHorizontalOffset());
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).getVerticalOffset());
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) + Float.intBitsToFloat(i2));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) o2).reset();
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) o2).preTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Path) o2).transform(o3);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor;
                    ((api.android.graphics.Paint) o2).setColor(i3);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o3 = api.android.graphics.Paint$Style.FILL_AND_STROKE;
                    ((api.android.graphics.Paint) o2).setStyle(o3);
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness);
                    ((api.android.graphics.Paint) o2).setStrokeWidth(Float.intBitsToFloat(i3));
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o3 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Canvas) arg1).drawPath(o2, o3);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Matrix) arg1).reset();
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    i0 = Float.floatToRawIntBits(-Float.intBitsToFloat(i0));
                    i1 = Float.floatToRawIntBits(-Float.intBitsToFloat(i1));
                    ((api.android.graphics.Matrix) arg1).preTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mOutlinePositionMatrix;
                    ((api.android.graphics.Path) arg1).transform(o0);
                case 18:
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.view.View$MeasureSpec.getMode(arg1);
                    i1 = api.android.view.View$MeasureSpec.getMode(arg2);
                    arg1 = api.android.view.View$MeasureSpec.getSize(arg1);
                    arg2 = api.android.view.View$MeasureSpec.getSize(arg2);
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize = i2;
                    i3 = ((api.android.view.View) self).getPaddingLeft();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft = i3;
                    i3 = ((api.android.view.View) self).getPaddingRight();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight = i3;
                    i3 = ((api.android.view.View) self).getPaddingTop();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop = i3;
                    i3 = ((api.android.view.View) self).getPaddingBottom();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom = i3;
                    i3 = 0x40000000;
                    if (i0 != i3) { block = 5; continue; }
                case 1:
                    if (i1 == i3) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSizeTextType;
                    if (i0 == 0) { block = 11; continue; }
                case 4:
                    i0 = 1;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mAutoSize = i0;
                    block = 11; continue;
                case 5:
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o5 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText;
                    i6 = ((api.java.lang.String) o5).length();
                    o7 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds;
                    ((api.android.graphics.Paint) o4).getTextBounds(o5, i2, i6, o7);
                    i2 = 0x3f7fff58;
                    if (i0 == i3) { block = 7; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextBounds;
                    arg1 = ((api.android.graphics.Rect) oA1).width();
                    arg1 = Float.floatToRawIntBits((float) arg1);
                    arg1 = Float.floatToRawIntBits(Float.intBitsToFloat(arg1) + Float.intBitsToFloat(i2));
                    arg1 = (int) Float.intBitsToFloat(arg1);
                case 7:
                    i0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft;
                    i4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight;
                    i0 = i0 + i4;
                    arg1 = arg1 + i0;
                    if (i1 == i3) { block = 11; continue; }
                case 8:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i3 = 0;
                    o3 = null;
                    i0 = ((api.android.graphics.Paint) o0).getFontMetricsInt(o3);
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = (int) Float.intBitsToFloat(i0);
                    i2 = -2147483648;
                    if (i1 != i2) { block = 10; continue; }
                case 9:
                    i0 = api.java.lang.Math.min(arg2, i0);
                case 10:
                    arg2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop;
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom;
                    arg2 = arg2 + i1;
                    arg2 = arg2 + i0;
                case 11:
                    ((api.android.view.View) self).setMeasuredDimension(arg1, arg2);
                    return;
            }
        }
    }

    /** setGravity(I)V */
    public static void setGravity(Object self, int arg1) throws Throwable {
        Object o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0x800007;
                    i1 = arg1 & i0;
                    i2 = 0x800003;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = arg1 | i2;
                case 2:
                    i1 = arg1 & 112;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = arg1 | 48;
                case 4:
                    i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mGravity;
                    if (arg1 == i1) { block = 6; continue; }
                case 5:
                    ((api.android.view.View) self).invalidate();
                case 6:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mGravity = arg1;
                    i1 = arg1 & 112;
                    i3 = -1082130432;
                    i4 = 0x3f800000;
                    i5 = 0;
                    o5 = null;
                    i6 = 48;
                    if (i1 == i6) { block = 10; continue; }
                case 7:
                    i6 = 80;
                    if (i1 == i6) { block = 9; continue; }
                case 8:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i5);
                    block = 11; continue;
                case 9:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i4);
                    block = 11; continue;
                case 10:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(i3);
                case 11:
                    arg1 = arg1 & i0;
                    i0 = 3;
                    if (arg1 == i0) { block = 17; continue; }
                case 12:
                    i0 = 5;
                    if (arg1 == i0) { block = 16; continue; }
                case 13:
                    if (arg1 == i2) { block = 17; continue; }
                case 14:
                    i0 = 0x800005;
                    if (arg1 == i0) { block = 16; continue; }
                case 15:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i5);
                    block = 18; continue;
                case 16:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i4);
                    block = 18; continue;
                case 17:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(i3);
                case 18:
                    return;
            }
        }
    }

    /** setRound(F)V */
    public static void setRound(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent);
                    i0 = -1082130432;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setRoundPercent(Float.intBitsToFloat(bits1));
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    block = 5; continue;
                case 4:
                    i0 = i1;
                case 5:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 13; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect = oA1;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 12; continue; }
                case 11:
                    oA1 = api.androidx.constraintlayout.utils.widget.MotionLabel$2.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel$2) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 12:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    o2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRound);
                    o3 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) oA1).addRoundRect(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    block = 14; continue;
                case 13:
                    ((api.android.view.View) self).setClipToOutline(i1);
                case 14:
                    if (i0 == 0) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).invalidateOutline();
                case 16:
                    return;
            }
        }
    }

    /** setRoundPercent(F)V */
    public static void setRoundPercent(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, o3 = null, o4 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent);
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(bits1));
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i2;
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 11; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath = oA1;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.androidx.constraintlayout.utils.widget.MotionLabel$1.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel$1) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 10:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = api.java.lang.Math.min(bits1, i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRoundPercent);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i4 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o4).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRect;
                    o3 = api.android.graphics.Path$Direction.CW;
                    ((api.android.graphics.Path) oA1).addRoundRect(o1, Float.intBitsToFloat(i2), Float.intBitsToFloat(i2), o3);
                    block = 12; continue;
                case 11:
                    ((api.android.view.View) self).setClipToOutline(i1);
                case 12:
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    ((api.android.view.View) self).invalidateOutline();
                case 14:
                    return;
            }
        }
    }

    /** setScaleFromTextSize(F)V */
    public static void setScaleFromTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize = Float.intBitsToFloat(bits1);
        return;
    }

    /** setText(Ljava/lang/CharSequence;)V */
    public static void setText(Object self, Object arg1) throws Throwable {
        arg1 = ((api.java.lang.CharSequence) arg1).$toString();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mText = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextBackgroundPanX(F)V */
    public static void setTextBackgroundPanX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextBackgroundPanY(F)V */
    public static void setTextBackgroundPanY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBackgroundPanY = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextBackgroundRotate(F)V */
    public static void setTextBackgroundRotate(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mRotate = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextBackgroundZoom(F)V */
    public static void setTextBackgroundZoom(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mZoom = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextFillColor(I)V */
    public static void setTextFillColor(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextOutlineColor(I)V */
    public static void setTextOutlineColor(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineColor = arg1;
        arg1 = 1;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextOutlineThickness(F)V */
    public static void setTextOutlineThickness(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(bits1);
                    i0 = 1;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = i0;
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 2; continue; }
                case 1:
                    bits1 = 0x3f800000;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness = Float.intBitsToFloat(bits1);
                    bits1 = 0;
                    oA1 = null;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mUseOutline = bits1;
                case 2:
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTextPanX(F)V */
    public static void setTextPanX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanX = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextPanY(F)V */
    public static void setTextPanY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextPanY = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextSize(F)V */
    public static void setTextSize(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize = Float.intBitsToFloat(bits1);
                    o0 = api.androidx.constraintlayout.utils.widget.MotionLabel.TAG;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getLoc();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "  ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(bits1));
                    o2 = " / ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    ((api.java.lang.StringBuilder) o1).append(Float.intBitsToFloat(i2));
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    api.android.util.Log.v(o0, o1);
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    i1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                case 3:
                    ((api.android.graphics.Paint) o0).setTextSize(Float.intBitsToFloat(bits1));
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    bits1 = api.java.lang.Float.isNaN(Float.intBitsToFloat(bits1));
                    if (bits1 == 0) { block = 5; continue; }
                case 4:
                    bits1 = 0x3f800000;
                    block = 6; continue;
                case 5:
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mBaseTextSize);
                    bits1 = Float.floatToRawIntBits(Float.intBitsToFloat(bits1) / Float.intBitsToFloat(i0));
                case 6:
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).buildShape(Float.intBitsToFloat(bits1));
                    ((api.android.view.View) self).requestLayout();
                    ((api.android.view.View) self).invalidate();
                    return;
            }
        }
    }

    /** setTextureHeight(F)V */
    public static void setTextureHeight(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureHeight = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTextureWidth(F)V */
    public static void setTextureWidth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextureWidth = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).updateShaderMatrix();
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setTypeface(Landroid/graphics/Typeface;)V */
    public static void setTypeface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    o0 = ((api.android.graphics.Paint) o0).getTypeface();
                    if (o0 == arg1) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
                    ((api.android.graphics.Paint) o0).setTypeface(arg1);
                    arg1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mLayout;
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mLayout = arg1;
                    ((api.android.view.View) self).requestLayout();
                    ((api.android.view.View) self).invalidate();
                case 3:
                    return;
            }
        }
    }

    /** setupPath()V */
    public static void setupPath(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = ((api.android.view.View) self).getPaddingLeft();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingLeft = i0;
        i0 = ((api.android.view.View) self).getPaddingRight();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingRight = i0;
        i0 = ((api.android.view.View) self).getPaddingTop();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingTop = i0;
        i0 = ((api.android.view.View) self).getPaddingBottom();
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaddingBottom = i0;
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mFontFamily;
        i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTypefaceIndex;
        i2 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mStyleIndex;
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setTypefaceFromAttrs(o0, i1, i2);
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        i1 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextFillColor;
        ((api.android.graphics.Paint) o0).setColor(i1);
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextOutlineThickness);
        ((api.android.graphics.Paint) o0).setStrokeWidth(Float.intBitsToFloat(i1));
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        o1 = api.android.graphics.Paint$Style.FILL_AND_STROKE;
        ((api.android.graphics.Paint) o0).setStyle(o1);
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        i1 = 128;
        ((api.android.graphics.Paint) o0).setFlags(i1);
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mTextSize);
        ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).setTextSize(Float.intBitsToFloat(i0));
        o0 = ((api.androidx.constraintlayout.utils.widget.MotionLabel) self).mPaint;
        i1 = 1;
        ((api.android.graphics.Paint) o0).setAntiAlias(i1);
        return;
    }
}
