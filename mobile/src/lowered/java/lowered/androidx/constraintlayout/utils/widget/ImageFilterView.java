package lowered.androidx.constraintlayout.utils.widget;

/** ImageFilterView.java (androidx.constraintlayout.utils.widget.ImageFilterView) */
public final class ImageFilterView {
    /** Landroid/graphics/drawable/Drawable; */
    public Object mAltDrawable;
    public float mCrossfade;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mDrawable;
    /** Landroidx/constraintlayout/utils/widget/ImageFilterView$ImageMatrix; */
    public Object mImageMatrix;
    /** Landroid/graphics/drawable/LayerDrawable; */
    public Object mLayer;
    /** [Landroid/graphics/drawable/Drawable; */
    public Object[] mLayers;
    public boolean mOverlay;
    public float mPanX;
    public float mPanY;
    /** Landroid/graphics/Path; */
    public Object mPath;
    /** Landroid/graphics/RectF; */
    public Object mRect;
    public float mRotate;
    public float mRound;
    public float mRoundPercent;
    /** Landroid/view/ViewOutlineProvider; */
    public Object mViewOutlineProvider;
    public float mZoom;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1);
        o0 = api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix.$allocate();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix = o0;
        i0 = 1;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable = o0;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent = Float.intBitsToFloat(i1);
        i1 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound = Float.intBitsToFloat(i1);
        i2 = 2;
        o2 = new api.android.graphics.drawable.Drawable[i2];
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers = o2;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate = Float.intBitsToFloat(i1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2);
        o0 = api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix.$allocate();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).$init();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix = o0;
        i0 = 1;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay = i0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable = o0;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent = Float.intBitsToFloat(i0);
        i0 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound = Float.intBitsToFloat(i0);
        i1 = 2;
        o1 = new api.android.graphics.drawable.Drawable[i1];
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers = o1;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate = Float.intBitsToFloat(i0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).init(arg1, arg2);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$init(arg1, arg2, arg3);
        oA3 = api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix.$allocate();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) oA3).$init();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix = oA3;
        arg3 = 1;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay = arg3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable = oA3;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = oA3;
        arg3 = 0;
        oA3 = null;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent = Float.intBitsToFloat(arg3);
        arg3 = 0x7fc00000;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound = Float.intBitsToFloat(arg3);
        i0 = 2;
        o0 = new api.android.graphics.drawable.Drawable[i0];
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers = o0;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate = Float.intBitsToFloat(arg3);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).init(arg1, arg2);
        return;
    }

    /** access$000(Landroidx/constraintlayout/utils/widget/ImageFilterView;)F */
    public static float access$000(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) arg1).mRoundPercent);
        return Float.intBitsToFloat(iA0);
    }

    /** access$100(Landroidx/constraintlayout/utils/widget/ImageFilterView;)F */
    public static float access$100(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) arg1).mRound);
        return Float.intBitsToFloat(iA0);
    }

    /** init(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void init(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 35; continue; }
                case 1:
                    arg1 = ((api.android.view.View) self).getContext();
                    o0 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView;
                    arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    iA2 = ((api.android.content.res.TypedArray) arg1).getIndexCount();
                    i0 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_altSrc;
                    o0 = ((api.android.content.res.TypedArray) arg1).getDrawable(i0);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable = o0;
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 2:
                    if (i1 >= iA2) { block = 28; continue; }
                case 3:
                    i2 = ((api.android.content.res.TypedArray) arg1).getIndex(i1);
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_crossfade;
                    i4 = 0;
                    o4 = null;
                    if (i2 != i3) { block = 5; continue; }
                case 4:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade = Float.intBitsToFloat(i2);
                    block = 27; continue;
                case 5:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_warmth;
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setWarmth(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 7:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_saturation;
                    if (i2 != i3) { block = 9; continue; }
                case 8:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setSaturation(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 9:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_contrast;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setContrast(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 11:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_brightness;
                    if (i2 != i3) { block = 13; continue; }
                case 12:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setBrightness(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 13:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_round;
                    if (i2 != i3) { block = 15; continue; }
                case 14:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getDimension(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setRound(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 15:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_roundPercent;
                    if (i2 != i3) { block = 17; continue; }
                case 16:
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i4)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setRoundPercent(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 17:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_overlay;
                    if (i2 != i3) { block = 19; continue; }
                case 18:
                    i3 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay;
                    i2 = ((api.android.content.res.TypedArray) arg1).getBoolean(i2, i3);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setOverlay(i2);
                    block = 27; continue;
                case 19:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_imagePanX;
                    if (i2 != i3) { block = 21; continue; }
                case 20:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setImagePanX(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 21:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_imagePanY;
                    if (i2 != i3) { block = 23; continue; }
                case 22:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setImagePanY(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 23:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_imageRotate;
                    if (i2 != i3) { block = 25; continue; }
                case 24:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setImageRotate(Float.intBitsToFloat(i2));
                    block = 27; continue;
                case 25:
                    i3 = api.androidx.constraintlayout.widget.R$styleable.ImageFilterView_imageZoom;
                    if (i2 != i3) { block = 27; continue; }
                case 26:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
                    i2 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg1).getFloat(i2, Float.intBitsToFloat(i3)));
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setImageZoom(Float.intBitsToFloat(i2));
                case 27:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 28:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    arg1 = ((api.android.widget.ImageView) self).getDrawable();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = arg1;
                    arg2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    if (arg2 == null) { block = 33; continue; }
                case 29:
                    if (arg1 == null) { block = 33; continue; }
                case 30:
                    arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    arg2 = ((api.android.widget.ImageView) self).getDrawable();
                    arg2 = ((api.android.graphics.drawable.Drawable) arg2).mutate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = arg2;
                    ((Object[]) arg1)[i0] = arg2;
                    arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    arg2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    arg2 = ((api.android.graphics.drawable.Drawable) arg2).mutate();
                    i1 = 1;
                    ((Object[]) arg1)[i1] = arg2;
                    arg1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    arg2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    ((api.android.graphics.drawable.LayerDrawable) arg1).$init(arg2);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer = arg1;
                    arg1 = ((api.android.graphics.drawable.LayerDrawable) arg1).getDrawable(i1);
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    i1 = 0x437f0000;
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i1));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    ((api.android.graphics.drawable.Drawable) arg1).setAlpha(iA2);
                    iA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay;
                    if (iA1 != 0) { block = 32; continue; }
                case 31:
                    arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer;
                    arg1 = ((api.android.graphics.drawable.LayerDrawable) arg1).getDrawable(i0);
                    iA2 = 0x3f800000;
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) - Float.intBitsToFloat(i0));
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) * Float.intBitsToFloat(i1));
                    iA2 = (int) Float.intBitsToFloat(iA2);
                    ((api.android.graphics.drawable.Drawable) arg1).setAlpha(iA2);
                case 32:
                    arg1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer;
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(arg1);
                    block = 35; continue;
                case 33:
                    arg1 = ((api.android.widget.ImageView) self).getDrawable();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = arg1;
                    if (arg1 == null) { block = 35; continue; }
                case 34:
                    arg2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = arg1;
                    ((Object[]) arg2)[i0] = arg1;
                case 35:
                    return;
            }
        }
    }

    /** setMatrix()V */
    public static void setMatrix(Object self) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = i1;
                    block = 8; continue;
                case 7:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
                case 8:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
                    i2 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    i2 = i1;
                    block = 11; continue;
                case 10:
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
                case 11:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
                    i3 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i3));
                    if (i3 == 0) { block = 13; continue; }
                case 12:
                    i3 = 0x3f800000;
                    block = 14; continue;
                case 13:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
                case 14:
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
                    i4 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i4));
                    if (i4 == 0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
                case 17:
                    o4 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o4).$init();
                    ((api.android.graphics.Matrix) o4).reset();
                    o5 = ((api.android.widget.ImageView) self).getDrawable();
                    i5 = ((api.android.graphics.drawable.Drawable) o5).getIntrinsicWidth();
                    i5 = Float.floatToRawIntBits((float) i5);
                    o6 = ((api.android.widget.ImageView) self).getDrawable();
                    i6 = ((api.android.graphics.drawable.Drawable) o6).getIntrinsicHeight();
                    i6 = Float.floatToRawIntBits((float) i6);
                    i7 = ((api.android.view.View) self).getWidth();
                    i7 = Float.floatToRawIntBits((float) i7);
                    i8 = ((api.android.view.View) self).getHeight();
                    i8 = Float.floatToRawIntBits((float) i8);
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i8));
                    i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i6) * Float.intBitsToFloat(i7));
                    i9 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i10));
                    if (i9 >= 0) { block = 19; continue; }
                case 18:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i5));
                    block = 20; continue;
                case 19:
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i6));
                case 20:
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i9));
                    ((api.android.graphics.Matrix) o4).postScale(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3));
                    i5 = Float.floatToRawIntBits(Float.intBitsToFloat(i5) * Float.intBitsToFloat(i3));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) - Float.intBitsToFloat(i5));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i9));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i7));
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i5));
                    i5 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i5));
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) * Float.intBitsToFloat(i6));
                    i6 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i6));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) + Float.intBitsToFloat(i8));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) - Float.intBitsToFloat(i3));
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i5));
                    ((api.android.graphics.Matrix) o4).postTranslate(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    i0 = 0x40000000;
                    i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) / Float.intBitsToFloat(i0));
                    i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) / Float.intBitsToFloat(i0));
                    ((api.android.graphics.Matrix) o4).postRotate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                    ((api.android.widget.ImageView) self).setImageMatrix(o4);
                    o0 = api.android.widget.ImageView$ScaleType.MATRIX;
                    ((api.android.widget.ImageView) self).setScaleType(o0);
                    return;
            }
        }
    }

    /** setOverlay(Z)V */
    public static void setOverlay(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay = arg1;
        return;
    }

    /** updateViewMatrix()V */
    public static void updateViewMatrix(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
                    i0 = api.java.lang.Float.isNaN(Float.intBitsToFloat(i0));
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.android.widget.ImageView$ScaleType.FIT_CENTER;
                    ((api.android.widget.ImageView) self).setScaleType(o0);
                    return;
                case 5:
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setMatrix();
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        ((api.android.view.View) self).$parent$draw(arg1);
        return;
    }

    /** getBrightness()F */
    public static float getBrightness(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mBrightness);
        return Float.intBitsToFloat(i0);
    }

    /** getContrast()F */
    public static float getContrast(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mContrast);
        return Float.intBitsToFloat(i0);
    }

    /** getCrossfade()F */
    public static float getCrossfade(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
        return Float.intBitsToFloat(i0);
    }

    /** getImagePanX()F */
    public static float getImagePanX(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX);
        return Float.intBitsToFloat(i0);
    }

    /** getImagePanY()F */
    public static float getImagePanY(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY);
        return Float.intBitsToFloat(i0);
    }

    /** getImageRotate()F */
    public static float getImageRotate(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate);
        return Float.intBitsToFloat(i0);
    }

    /** getImageZoom()F */
    public static float getImageZoom(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom);
        return Float.intBitsToFloat(i0);
    }

    /** getRound()F */
    public static float getRound(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound);
        return Float.intBitsToFloat(i0);
    }

    /** getRoundPercent()F */
    public static float getRoundPercent(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent);
        return Float.intBitsToFloat(i0);
    }

    /** getSaturation()F */
    public static float getSaturation(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mSaturation);
        return Float.intBitsToFloat(i0);
    }

    /** getWarmth()F */
    public static float getWarmth(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mWarmth);
        return Float.intBitsToFloat(i0);
    }

    /** layout(IIII)V */
    public static void layout(Object self, int arg1, int arg2, int arg3, int arg4) throws Throwable {
        ((api.android.view.View) self).$parent$layout(arg1, arg2, arg3, arg4);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setMatrix();
        return;
    }

    /** setAltImageResource(I)V */
    public static void setAltImageResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i1 = 0;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        oA1 = ((api.android.graphics.drawable.Drawable) oA1).mutate();
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable = oA1;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
        i1 = 0;
        o1 = null;
        o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable;
        ((Object[]) o0)[i1] = o2;
        i1 = 1;
        ((Object[]) o0)[i1] = oA1;
        oA1 = api.android.graphics.drawable.LayerDrawable.$allocate();
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
        ((api.android.graphics.drawable.LayerDrawable) oA1).$init(o0);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer = oA1;
        ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(oA1);
        arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setCrossfade(Float.intBitsToFloat(arg1));
        return;
    }

    /** setBrightness(F)V */
    public static void setBrightness(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mBrightness = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).updateMatrix(self);
        return;
    }

    /** setContrast(F)V */
    public static void setContrast(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mContrast = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).updateMatrix(self);
        return;
    }

    /** setCrossfade(F)V */
    public static void setCrossfade(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o1 = null, oA1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade = Float.intBitsToFloat(bits1);
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    if (oA1 == null) { block = 4; continue; }
                case 1:
                    bits1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mOverlay;
                    i0 = 0x437f0000;
                    if (bits1 != 0) { block = 3; continue; }
                case 2:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer;
                    i1 = 0;
                    o1 = null;
                    oA1 = ((api.android.graphics.drawable.LayerDrawable) oA1).getDrawable(i1);
                    i1 = 0x3f800000;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) - Float.intBitsToFloat(i2));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i1 = (int) Float.intBitsToFloat(i1);
                    ((api.android.graphics.drawable.Drawable) oA1).setAlpha(i1);
                case 3:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer;
                    i1 = 1;
                    oA1 = ((api.android.graphics.drawable.LayerDrawable) oA1).getDrawable(i1);
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i0));
                    i0 = (int) Float.intBitsToFloat(i1);
                    ((api.android.graphics.drawable.Drawable) oA1).setAlpha(i0);
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer;
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(oA1);
                case 4:
                    return;
            }
        }
    }

    /** setImageDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setImageDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    arg1 = ((api.android.graphics.drawable.Drawable) arg1).mutate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = arg1;
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = arg1;
                    iA1 = 1;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    ((Object[]) o0)[iA1] = o1;
                    arg1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    ((api.android.graphics.drawable.LayerDrawable) arg1).$init(o0);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer = arg1;
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(arg1);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setCrossfade(Float.intBitsToFloat(iA1));
                    block = 4; continue;
                case 3:
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(arg1);
                case 4:
                    return;
            }
        }
    }

    /** setImagePanX(F)V */
    public static void setImagePanX(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanX = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).updateViewMatrix();
        return;
    }

    /** setImagePanY(F)V */
    public static void setImagePanY(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPanY = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).updateViewMatrix();
        return;
    }

    /** setImageResource(I)V */
    public static void setImageResource(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.view.View) self).getContext();
                    oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
                    oA1 = ((api.android.graphics.drawable.Drawable) oA1).mutate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mDrawable = oA1;
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    i1 = 0;
                    o1 = null;
                    ((Object[]) o0)[i1] = oA1;
                    arg1 = 1;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mAltDrawable;
                    ((Object[]) o0)[arg1] = o1;
                    oA1 = api.android.graphics.drawable.LayerDrawable.$allocate();
                    o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayers;
                    ((api.android.graphics.drawable.LayerDrawable) oA1).$init(o0);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mLayer = oA1;
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageDrawable(oA1);
                    arg1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mCrossfade);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setCrossfade(Float.intBitsToFloat(arg1));
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatImageView) self).$parent$setImageResource(arg1);
                case 3:
                    return;
            }
        }
    }

    /** setImageRotate(F)V */
    public static void setImageRotate(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRotate = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).updateViewMatrix();
        return;
    }

    /** setImageZoom(F)V */
    public static void setImageZoom(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mZoom = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).updateViewMatrix();
        return;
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
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound = Float.intBitsToFloat(bits1);
                    bits1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent);
                    i0 = -1082130432;
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent = Float.intBitsToFloat(i0);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).setRoundPercent(Float.intBitsToFloat(bits1));
                    return;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound);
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
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 13; continue; }
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect = oA1;
                case 10:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 12; continue; }
                case 11:
                    oA1 = api.androidx.constraintlayout.utils.widget.ImageFilterView$2.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView$2) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 12:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    o2 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o2).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
                    i2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRound);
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
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent);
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
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent = Float.intBitsToFloat(bits1);
                    i3 = 0;
                    o3 = null;
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (bits1 == 0) { block = 11; continue; }
                case 4:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    if (oA1 != null) { block = 6; continue; }
                case 5:
                    oA1 = api.android.graphics.Path.$allocate();
                    ((api.android.graphics.Path) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath = oA1;
                case 6:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    oA1 = api.android.graphics.RectF.$allocate();
                    ((api.android.graphics.RectF) oA1).$init();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect = oA1;
                case 8:
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mViewOutlineProvider;
                    if (oA1 != null) { block = 10; continue; }
                case 9:
                    oA1 = api.androidx.constraintlayout.utils.widget.ImageFilterView$1.$allocate();
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView$1) oA1).$init(self);
                    ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mViewOutlineProvider = oA1;
                    ((api.android.view.View) self).setOutlineProvider(oA1);
                case 10:
                    ((api.android.view.View) self).setClipToOutline(i2);
                    bits1 = ((api.android.view.View) self).getWidth();
                    i1 = ((api.android.view.View) self).getHeight();
                    i2 = api.java.lang.Math.min(bits1, i1);
                    i2 = Float.floatToRawIntBits((float) i2);
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRoundPercent);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) * Float.intBitsToFloat(i4));
                    i4 = 0x40000000;
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i4));
                    o4 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
                    bits1 = Float.floatToRawIntBits((float) bits1);
                    i1 = Float.floatToRawIntBits((float) i1);
                    ((api.android.graphics.RectF) o4).set(Float.intBitsToFloat(i3), Float.intBitsToFloat(i3), Float.intBitsToFloat(bits1), Float.intBitsToFloat(i1));
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    ((api.android.graphics.Path) oA1).reset();
                    oA1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mPath;
                    o1 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mRect;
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

    /** setSaturation(F)V */
    public static void setSaturation(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mSaturation = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).updateMatrix(self);
        return;
    }

    /** setWarmth(F)V */
    public static void setWarmth(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.utils.widget.ImageFilterView) self).mImageMatrix;
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).mWarmth = Float.intBitsToFloat(bits1);
        ((api.androidx.constraintlayout.utils.widget.ImageFilterView$ImageMatrix) o0).updateMatrix(self);
        return;
    }
}
