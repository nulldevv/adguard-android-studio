package lowered.androidx.appcompat.widget;

/** SwitchCompat.java (androidx.appcompat.widget.SwitchCompat) */
public final class SwitchCompat {
    public static final String ACCESSIBILITY_EVENT_CLASS_NAME = "android.widget.Switch";
    /** [I */
    public static int[] CHECKED_STATE_SET;
    public static final int MONOSPACE = 3;
    public static final int SANS = 1;
    public static final int SERIF = 2;
    public static final int THUMB_ANIMATION_DURATION = 250;
    /** Landroid/util/Property; */
    public static Object THUMB_POS;
    public static final int TOUCH_MODE_DOWN = 1;
    public static final int TOUCH_MODE_DRAGGING = 2;
    public static int TOUCH_MODE_IDLE;
    /** Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public Object mAppCompatEmojiTextHelper;
    /** Landroidx/appcompat/widget/SwitchCompat$EmojiCompatInitCallback; */
    public Object mEmojiCompatInitCallback;
    public boolean mEnforceSwitchWidth;
    public boolean mHasThumbTint;
    public boolean mHasThumbTintMode;
    public boolean mHasTrackTint;
    public boolean mHasTrackTintMode;
    public int mMinFlingVelocity;
    /** Landroid/text/Layout; */
    public Object mOffLayout;
    /** Landroid/text/Layout; */
    public Object mOnLayout;
    /** Landroid/animation/ObjectAnimator; */
    public Object mPositionAnimator;
    public boolean mShowText;
    public boolean mSplitTrack;
    public int mSwitchBottom;
    public int mSwitchHeight;
    public int mSwitchLeft;
    public int mSwitchMinWidth;
    public int mSwitchPadding;
    public int mSwitchRight;
    public int mSwitchTop;
    /** Landroid/text/method/TransformationMethod; */
    public Object mSwitchTransformationMethod;
    public int mSwitchWidth;
    /** Landroid/graphics/Rect; */
    public Object mTempRect;
    /** Landroid/content/res/ColorStateList; */
    public Object mTextColors;
    /** Landroidx/appcompat/widget/AppCompatTextHelper; */
    public Object mTextHelper;
    /** Ljava/lang/CharSequence; */
    public Object mTextOff;
    /** Ljava/lang/CharSequence; */
    public Object mTextOffTransformed;
    /** Ljava/lang/CharSequence; */
    public Object mTextOn;
    /** Ljava/lang/CharSequence; */
    public Object mTextOnTransformed;
    /** Landroid/text/TextPaint; */
    public Object mTextPaint;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mThumbDrawable;
    public float mThumbPosition;
    public int mThumbTextPadding;
    /** Landroid/content/res/ColorStateList; */
    public Object mThumbTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mThumbTintMode;
    public int mThumbWidth;
    public int mTouchMode;
    public int mTouchSlop;
    public float mTouchX;
    public float mTouchY;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mTrackDrawable;
    /** Landroid/content/res/ColorStateList; */
    public Object mTrackTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mTrackTintMode;
    /** Landroid/view/VelocityTracker; */
    public Object mVelocityTracker;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        o0 = api.androidx.appcompat.widget.SwitchCompat$1.$allocate();
        o1 = api.java.lang.Float.class;
        o2 = "thumbPos";
        ((api.androidx.appcompat.widget.SwitchCompat$1) o0).$init(o1, o2);
        api.androidx.appcompat.widget.SwitchCompat.THUMB_POS = o0;
        i0 = 0x10100a0;
        o0 = new int[] {i0};
        api.androidx.appcompat.widget.SwitchCompat.CHECKED_STATE_SET = o0;
        return;
    }

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SwitchCompat) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.appcompat.R$attr.switchStyle;
        ((api.androidx.appcompat.widget.SwitchCompat) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$init(arg1, arg2, arg3);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintList = o0;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode = o0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint = i1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode = i1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintList = o0;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode = o0;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint = i1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode = i1;
                    o2 = api.android.view.VelocityTracker.obtain();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mVelocityTracker = o2;
                    i2 = 1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mEnforceSwitchWidth = i2;
                    o3 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o3).$init();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect = o3;
                    o3 = ((api.android.view.View) self).getContext();
                    api.androidx.appcompat.widget.ThemeUtils.checkAppCompatTheme(self, o3);
                    o3 = api.android.text.TextPaint.$allocate();
                    ((api.android.text.TextPaint) o3).$init(i2);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint = o3;
                    o4 = ((api.android.view.View) self).getResources();
                    o4 = ((api.android.content.res.Resources) o4).getDisplayMetrics();
                    i4 = Float.floatToRawIntBits(((api.android.util.DisplayMetrics) o4).density);
                    ((api.android.text.TextPaint) o3).density = Float.intBitsToFloat(i4);
                    o3 = api.androidx.appcompat.R$styleable.SwitchCompat;
                    o3 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o3, arg3, i1);
                    o6 = api.androidx.appcompat.R$styleable.SwitchCompat;
                    o8 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getWrappedTypeArray();
                    i10 = 0;
                    o10 = null;
                    o4 = self;
                    o5 = arg1;
                    o7 = arg2;
                    i9 = arg3;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o4, o5, o6, o7, o8, i9, i10);
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_android_thumb;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDrawable(i4);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable = o4;
                    if (o4 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o4).setCallback(self);
                case 2:
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_track;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDrawable(i4);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable = o4;
                    if (o4 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o4).setCallback(self);
                case 4:
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_android_textOn;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getText(i4);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOnInternal(o4);
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_android_textOff;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getText(i4);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOffInternal(o4);
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_showText;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getBoolean(i4, i2);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText = i4;
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_thumbTextPadding;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDimensionPixelSize(i4, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTextPadding = i4;
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_switchMinWidth;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDimensionPixelSize(i4, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchMinWidth = i4;
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_switchPadding;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getDimensionPixelSize(i4, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchPadding = i4;
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_splitTrack;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getBoolean(i4, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSplitTrack = i4;
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_thumbTint;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getColorStateList(i4);
                    if (o4 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintList = o4;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint = i2;
                case 6:
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_thumbTintMode;
                    i5 = -1;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(i4, i5);
                    o4 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(i4, o0);
                    o6 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode;
                    if (o6 == o4) { block = 8; continue; }
                case 7:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode = o4;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode = i2;
                case 8:
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint;
                    if (i4 != 0) { block = 10; continue; }
                case 9:
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode;
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).applyThumbTint();
                case 11:
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_trackTint;
                    o4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getColorStateList(i4);
                    if (o4 == null) { block = 13; continue; }
                case 12:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintList = o4;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint = i2;
                case 13:
                    i4 = api.androidx.appcompat.R$styleable.SwitchCompat_trackTintMode;
                    i4 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getInt(i4, i5);
                    o0 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(i4, o0);
                    o4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode;
                    if (o4 == o0) { block = 15; continue; }
                case 14:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode = o0;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode = i2;
                case 15:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint;
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode;
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).applyTrackTint();
                case 18:
                    i0 = api.androidx.appcompat.R$styleable.SwitchCompat_switchTextAppearance;
                    i0 = ((api.androidx.appcompat.widget.TintTypedArray) o3).getResourceId(i0, i1);
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchTextAppearance(arg1, i0);
                case 20:
                    o0 = api.androidx.appcompat.widget.AppCompatTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).$init(self);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextHelper = o0;
                    ((api.androidx.appcompat.widget.AppCompatTextHelper) o0).loadFromAttributes(arg2, arg3);
                    ((api.androidx.appcompat.widget.TintTypedArray) o3).recycle();
                    arg1 = api.android.view.ViewConfiguration.get(arg1);
                    i0 = ((api.android.view.ViewConfiguration) arg1).getScaledTouchSlop();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchSlop = i0;
                    iA1 = ((api.android.view.ViewConfiguration) arg1).getScaledMinimumFlingVelocity();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mMinFlingVelocity = iA1;
                    arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) arg1).loadFromAttributes(arg2, arg3);
                    ((api.android.view.View) self).refreshDrawableState();
                    iA1 = ((api.android.widget.CompoundButton) self).isChecked();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setChecked(iA1);
                    return;
            }
        }
    }

    /** animateThumbToCheckedState(Z)V */
    public static void animateThumbToCheckedState(Object self, int arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, oA1 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = 0x3f800000;
                    block = 3; continue;
                case 2:
                    arg1 = 0;
                    oA1 = null;
                case 3:
                    o1 = api.androidx.appcompat.widget.SwitchCompat.THUMB_POS;
                    o2 = new float[i0];
                    i3 = 0;
                    o3 = null;
                    ((float[]) o2)[i3] = Float.intBitsToFloat(arg1);
                    oA1 = api.android.animation.ObjectAnimator.ofFloat(self, o1, o2);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator = oA1;
                    l1 = 250L;
                    ((api.android.animation.ObjectAnimator) oA1).setDuration(l1);
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator;
                    ((api.android.animation.ObjectAnimator) oA1).setAutoCancel(i0);
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator;
                    ((api.android.animation.ObjectAnimator) oA1).start();
                    return;
            }
        }
    }

    /** applyThumbTint()V */
    public static void applyThumbTint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode;
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable = o0;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 5:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o1);
                case 7:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    return;
            }
        }
    }

    /** applyTrackTint()V */
    public static void applyTrackTint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode;
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable = o0;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 5:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o1);
                case 7:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    o1 = ((api.android.view.View) self).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    return;
            }
        }
    }

    /** cancelPositionAnimator()V */
    public static void cancelPositionAnimator(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.animation.Animator) o0).cancel();
                case 2:
                    return;
            }
        }
    }

    /** cancelSuperTouch(Landroid/view/MotionEvent;)V */
    public static void cancelSuperTouch(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        arg1 = api.android.view.MotionEvent.obtain(arg1);
        i0 = 3;
        ((api.android.view.MotionEvent) arg1).setAction(i0);
        ((api.android.view.View) self).$parent$onTouchEvent(arg1);
        ((api.android.view.MotionEvent) arg1).recycle();
        return;
    }

    /** constrain(FFF)F */
    public static float constrain(float arg1, float arg2, float arg3) throws Throwable {
        int bits0 = Float.floatToRawIntBits(arg1);
        int bits1 = Float.floatToRawIntBits(arg2);
        int bits2 = Float.floatToRawIntBits(arg3);
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits1));
                    if (i0 >= 0) { block = 2; continue; }
                case 1:
                    bits0 = bits1;
                    block = 4; continue;
                case 2:
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits0), Float.intBitsToFloat(bits2));
                    if (bits1 <= 0) { block = 4; continue; }
                case 3:
                    bits0 = bits2;
                case 4:
                    return Float.intBitsToFloat(bits0);
            }
        }
    }

    /** doTransformForOnOffText(Ljava/lang/CharSequence;)Ljava/lang/CharSequence; */
    public static Object doTransformForOnOffText(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTransformationMethod;
                    o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).wrapTransformationMethod(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.android.text.method.TransformationMethod) o0).getTransformation(arg1, self);
                case 2:
                    return arg1;
            }
        }
    }

    /** getEmojiTextViewHelper()Landroidx/appcompat/widget/AppCompatEmojiTextHelper; */
    public static Object getEmojiTextViewHelper(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mAppCompatEmojiTextHelper;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.AppCompatEmojiTextHelper.$allocate();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).$init(self);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mAppCompatEmojiTextHelper = o0;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mAppCompatEmojiTextHelper;
                    return o0;
            }
        }
    }

    /** getTargetCheckedState()Z */
    public static int getTargetCheckedState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
                    i1 = 0x3f000000;
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1));
                    if (i0 <= 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** getThumbOffset()I */
    public static int getThumbOffset(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0x3f800000;
                    i1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i1));
                    block = 3; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
                case 3:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbScrollRange();
                    i1 = Float.floatToRawIntBits((float) i1);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) * Float.intBitsToFloat(i1));
                    i1 = 0x3f000000;
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i1));
                    i0 = (int) Float.intBitsToFloat(i0);
                    return i0;
            }
        }
    }

    /** getThumbScrollRange()I */
    public static int getThumbScrollRange(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o0 == null) { block = 5; continue; }
                case 1:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    ((api.android.graphics.drawable.Drawable) o0).getPadding(o1);
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.appcompat.widget.DrawableUtils.getOpticalBounds(o0);
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.appcompat.widget.DrawableUtils.INSETS_NONE;
                case 4:
                    i2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth;
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbWidth;
                    i2 = i2 - i3;
                    i3 = ((api.android.graphics.Rect) o1).left;
                    i2 = i2 - i3;
                    i1 = ((api.android.graphics.Rect) o1).right;
                    i2 = i2 - i1;
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i2 = i2 - i1;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i2 = i2 - i0;
                    return i2;
                case 5:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** hitThumb(FF)Z */
    public static int hitThumb(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbOffset();
                    o2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    o3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    ((api.android.graphics.drawable.Drawable) o2).getPadding(o3);
                    i2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTop;
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchSlop;
                    i2 = i2 - i3;
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchLeft;
                    i4 = i4 + i0;
                    i4 = i4 - i3;
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbWidth;
                    i0 = i0 + i4;
                    o5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    i6 = ((api.android.graphics.Rect) o5).left;
                    i0 = i0 + i6;
                    i5 = ((api.android.graphics.Rect) o5).right;
                    i0 = i0 + i5;
                    i0 = i0 + i3;
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchBottom;
                    i5 = i5 + i3;
                    i3 = Float.floatToRawIntBits((float) i4);
                    i3 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i3));
                    if (i3 <= 0) { block = 7; continue; }
                case 3:
                    i0 = Float.floatToRawIntBits((float) i0);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits1), Float.intBitsToFloat(i0));
                    if (bits1 >= 0) { block = 7; continue; }
                case 4:
                    bits1 = Float.floatToRawIntBits((float) i2);
                    bits1 = bridge.Runtime.cmpl(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (bits1 <= 0) { block = 7; continue; }
                case 5:
                    bits1 = Float.floatToRawIntBits((float) i5);
                    bits1 = bridge.Runtime.cmpg(Float.intBitsToFloat(bits2), Float.intBitsToFloat(bits1));
                    if (bits1 >= 0) { block = 7; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** makeLayout(Ljava/lang/CharSequence;)Landroid/text/Layout; */
    public static Object makeLayout(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null, o8 = null;
        int i0 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = api.android.text.StaticLayout.$allocate();
                    o2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    i0 = Float.floatToRawIntBits(api.android.text.Layout.getDesiredWidth(arg1, o2));
                    l0 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l0 = Double.doubleToRawLongBits(api.java.lang.Math.ceil(Double.longBitsToDouble(l0)));
                    i0 = (int) Double.longBitsToDouble(l0);
                case 2:
                    i3 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o4 = api.android.text.Layout$Alignment.ALIGN_NORMAL;
                    i6 = 0;
                    o6 = null;
                    i7 = 1;
                    i5 = 0x3f800000;
                    o0 = o8;
                    o1 = arg1;
                    ((api.android.text.StaticLayout) o0).$init(o1, o2, i3, o4, Float.intBitsToFloat(i5), Float.intBitsToFloat(i6), i7);
                    return o8;
            }
        }
    }

    /** setOffStateDescriptionOnRAndAbove()V */
    public static void setOffStateDescriptionOnRAndAbove(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.androidx.appcompat.R$string.abc_capital_off;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                case 3:
                    api.androidx.core.view.ViewCompat.setStateDescription(self, o0);
                case 4:
                    return;
            }
        }
    }

    /** setOnStateDescriptionOnRAndAbove()V */
    public static void setOnStateDescriptionOnRAndAbove(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 < i1) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.android.view.View) self).getResources();
                    i1 = api.androidx.appcompat.R$string.abc_capital_on;
                    o0 = ((api.android.content.res.Resources) o0).getString(i1);
                case 3:
                    api.androidx.core.view.ViewCompat.setStateDescription(self, o0);
                case 4:
                    return;
            }
        }
    }

    /** setSwitchTypefaceByIndex(II)V */
    public static void setSwitchTypefaceByIndex(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 == i0) { block = 6; continue; }
                case 1:
                    i0 = 2;
                    if (arg1 == i0) { block = 5; continue; }
                case 2:
                    i0 = 3;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 7; continue;
                case 4:
                    oA1 = api.android.graphics.Typeface.MONOSPACE;
                    block = 7; continue;
                case 5:
                    oA1 = api.android.graphics.Typeface.SERIF;
                    block = 7; continue;
                case 6:
                    oA1 = api.android.graphics.Typeface.SANS_SERIF;
                case 7:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchTypeface(oA1, arg2);
                    return;
            }
        }
    }

    /** setTextOffInternal(Ljava/lang/CharSequence;)V */
    public static void setTextOffInternal(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff = arg1;
                    arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).doTransformForOnOffText(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOffTransformed = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mOffLayout = arg1;
                    iA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setupEmojiCompatLoadCallback();
                case 2:
                    return;
            }
        }
    }

    /** setTextOnInternal(Ljava/lang/CharSequence;)V */
    public static void setTextOnInternal(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn = arg1;
                    arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).doTransformForOnOffText(arg1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOnTransformed = arg1;
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mOnLayout = arg1;
                    iA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setupEmojiCompatLoadCallback();
                case 2:
                    return;
            }
        }
    }

    /** setupEmojiCompatLoadCallback()V */
    public static void setupEmojiCompatLoadCallback(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mEmojiCompatInitCallback;
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mAppCompatEmojiTextHelper;
                    i0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).isEnabled();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = api.androidx.emoji2.text.EmojiCompat.isConfigured();
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = api.androidx.emoji2.text.EmojiCompat.get();
                    i1 = ((api.androidx.emoji2.text.EmojiCompat) o0).getLoadState();
                    i2 = 3;
                    if (i1 == i2) { block = 6; continue; }
                case 5:
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    o1 = api.androidx.appcompat.widget.SwitchCompat$EmojiCompatInitCallback.$allocate();
                    ((api.androidx.appcompat.widget.SwitchCompat$EmojiCompatInitCallback) o1).$init(self);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mEmojiCompatInitCallback = o1;
                    ((api.androidx.emoji2.text.EmojiCompat) o0).registerInitCallback(o1);
                case 7:
                    return;
            }
        }
    }

    /** stopDrag(Landroid/view/MotionEvent;)V */
    public static void stopDrag(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode = i0;
                    i1 = ((api.android.view.MotionEvent) arg1).getAction();
                    i2 = 1;
                    if (i1 != i2) { block = 3; continue; }
                case 1:
                    i1 = ((api.android.view.View) self).isEnabled();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i1 = i2;
                    block = 4; continue;
                case 3:
                    i1 = i0;
                case 4:
                    i3 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mVelocityTracker;
                    i4 = 1000;
                    ((api.android.view.VelocityTracker) o1).computeCurrentVelocity(i4);
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mVelocityTracker;
                    i1 = Float.floatToRawIntBits(((api.android.view.VelocityTracker) o1).getXVelocity());
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i1)));
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mMinFlingVelocity;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 <= 0) { block = 12; continue; }
                case 6:
                    i4 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 10; continue; }
                case 7:
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5));
                    if (i1 >= 0) { block = 9; continue; }
                case 8:
                    block = 14; continue;
                case 9:
                    i2 = i0;
                    block = 14; continue;
                case 10:
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(i5));
                    if (i1 <= 0) { block = 9; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    i2 = ((api.androidx.appcompat.widget.SwitchCompat) self).getTargetCheckedState();
                    block = 14; continue;
                case 13:
                    i2 = i3;
                case 14:
                    if (i2 == i3) { block = 16; continue; }
                case 15:
                    ((api.android.view.View) self).playSoundEffect(i0);
                case 16:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setChecked(i2);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).cancelSuperTouch(arg1);
                    return;
            }
        }
    }

    /** draw(Landroid/graphics/Canvas;)V */
    public static void draw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchLeft;
                    i2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTop;
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchRight;
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchBottom;
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbOffset();
                    i5 = i5 + i1;
                    o6 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o6 == null) { block = 2; continue; }
                case 1:
                    o6 = api.androidx.appcompat.widget.DrawableUtils.getOpticalBounds(o6);
                    block = 3; continue;
                case 2:
                    o6 = api.androidx.appcompat.widget.DrawableUtils.INSETS_NONE;
                case 3:
                    o7 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o7 == null) { block = 17; continue; }
                case 4:
                    ((api.android.graphics.drawable.Drawable) o7).getPadding(o0);
                    i7 = ((api.android.graphics.Rect) o0).left;
                    i5 = i5 + i7;
                    if (o6 == null) { block = 15; continue; }
                case 5:
                    i8 = ((api.android.graphics.Rect) o6).left;
                    if (i8 <= i7) { block = 7; continue; }
                case 6:
                    i8 = i8 - i7;
                    i1 = i1 + i8;
                case 7:
                    i7 = ((api.android.graphics.Rect) o6).top;
                    i8 = ((api.android.graphics.Rect) o0).top;
                    if (i7 <= i8) { block = 9; continue; }
                case 8:
                    i7 = i7 - i8;
                    i7 = i7 + i2;
                    block = 10; continue;
                case 9:
                    i7 = i2;
                case 10:
                    i8 = ((api.android.graphics.Rect) o6).right;
                    i9 = ((api.android.graphics.Rect) o0).right;
                    if (i8 <= i9) { block = 12; continue; }
                case 11:
                    i8 = i8 - i9;
                    i3 = i3 - i8;
                case 12:
                    i6 = ((api.android.graphics.Rect) o6).bottom;
                    i8 = ((api.android.graphics.Rect) o0).bottom;
                    if (i6 <= i8) { block = 14; continue; }
                case 13:
                    i6 = i6 - i8;
                    i6 = i4 - i6;
                    block = 16; continue;
                case 14:
                    i6 = i4;
                    block = 16; continue;
                case 15:
                    i7 = i2;
                    block = 14; continue;
                case 16:
                    o8 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    ((api.android.graphics.drawable.Drawable) o8).setBounds(i1, i7, i3, i6);
                case 17:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o1 == null) { block = 20; continue; }
                case 18:
                    ((api.android.graphics.drawable.Drawable) o1).getPadding(o0);
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i1 = i5 - i1;
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbWidth;
                    i5 = i5 + i3;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    i5 = i5 + i0;
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    ((api.android.graphics.drawable.Drawable) o0).setBounds(i1, i2, i5, i4);
                    o0 = ((api.android.view.View) self).getBackground();
                    if (o0 == null) { block = 20; continue; }
                case 19:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspotBounds(o0, i1, i2, i5, i4);
                case 20:
                    ((api.android.view.View) self).$parent$draw(arg1);
                    return;
            }
        }
    }

    /** drawableHotspotChanged(FF)V */
    public static void drawableHotspotChanged(Object self, float arg1, float arg2) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$drawableHotspotChanged(Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspot(o0, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    api.androidx.core.graphics.drawable.DrawableCompat.setHotspot(o0, Float.intBitsToFloat(bits1), Float.intBitsToFloat(bits2));
                case 4:
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$drawableStateChanged();
                    o0 = ((api.android.view.View) self).getDrawableState();
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    i2 = ((api.android.graphics.drawable.Drawable) o1).isStateful();
                    if (i2 == 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.android.graphics.drawable.Drawable) o1).setState(o0);
                    block = 4; continue;
                case 3:
                    i1 = 0;
                    o1 = null;
                case 4:
                    o2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o2 == null) { block = 7; continue; }
                case 5:
                    i3 = ((api.android.graphics.drawable.Drawable) o2).isStateful();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    i0 = ((api.android.graphics.drawable.Drawable) o2).setState(o0);
                    i1 = i1 | i0;
                case 7:
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    ((api.android.view.View) self).invalidate();
                case 9:
                    return;
            }
        }
    }

    /** getCompoundPaddingLeft()I */
    public static int getCompoundPaddingLeft(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.CompoundButton) self).$parent$getCompoundPaddingLeft();
                    return i0;
                case 2:
                    i0 = ((api.android.widget.CompoundButton) self).$parent$getCompoundPaddingLeft();
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth;
                    i0 = i0 + i1;
                    o1 = ((api.android.widget.TextView) self).getText();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchPadding;
                    i0 = i0 + i1;
                case 4:
                    return i0;
            }
        }
    }

    /** getCompoundPaddingRight()I */
    public static int getCompoundPaddingRight(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.widget.CompoundButton) self).$parent$getCompoundPaddingRight();
                    return i0;
                case 2:
                    i0 = ((api.android.widget.CompoundButton) self).$parent$getCompoundPaddingRight();
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth;
                    i0 = i0 + i1;
                    o1 = ((api.android.widget.TextView) self).getText();
                    i1 = api.android.text.TextUtils.isEmpty(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchPadding;
                    i0 = i0 + i1;
                case 4:
                    return i0;
            }
        }
    }

    /** getCustomSelectionActionModeCallback()Landroid/view/ActionMode$Callback; */
    public static Object getCustomSelectionActionModeCallback(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.android.widget.TextView) self).$parent$getCustomSelectionActionModeCallback();
        o0 = api.androidx.core.widget.TextViewCompat.unwrapCustomSelectionActionModeCallback(o0);
        return o0;
    }

    /** getShowText()Z */
    public static int getShowText(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
        return i0;
    }

    /** getSplitTrack()Z */
    public static int getSplitTrack(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSplitTrack;
        return i0;
    }

    /** getSwitchMinWidth()I */
    public static int getSwitchMinWidth(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchMinWidth;
        return i0;
    }

    /** getSwitchPadding()I */
    public static int getSwitchPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchPadding;
        return i0;
    }

    /** getTextOff()Ljava/lang/CharSequence; */
    public static Object getTextOff(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
        return o0;
    }

    /** getTextOn()Ljava/lang/CharSequence; */
    public static Object getTextOn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
        return o0;
    }

    /** getThumbDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getThumbDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
        return o0;
    }

    /** getThumbPosition()F */
    public static float getThumbPosition(Object self) throws Throwable {
        int i0 = 0;
        i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
        return Float.intBitsToFloat(i0);
    }

    /** getThumbTextPadding()I */
    public static int getThumbTextPadding(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTextPadding;
        return i0;
    }

    /** getThumbTintList()Landroid/content/res/ColorStateList; */
    public static Object getThumbTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintList;
        return o0;
    }

    /** getThumbTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getThumbTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode;
        return o0;
    }

    /** getTrackDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getTrackDrawable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
        return o0;
    }

    /** getTrackTintList()Landroid/content/res/ColorStateList; */
    public static Object getTrackTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintList;
        return o0;
    }

    /** getTrackTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getTrackTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode;
        return o0;
    }

    /** isEmojiCompatEnabled()Z */
    public static int isEmojiCompatEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
        i0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).isEnabled();
        return i0;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$jumpDrawablesToCurrentState();
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator;
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    i0 = ((api.android.animation.Animator) o0).isStarted();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator;
                    ((api.android.animation.Animator) o0).end();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mPositionAnimator = o0;
                case 7:
                    return;
            }
        }
    }

    /** onCreateDrawableState(I)[I */
    public static Object onCreateDrawableState(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 + 1;
                    oA1 = ((api.android.widget.CompoundButton) self).$parent$onCreateDrawableState(arg1);
                    i0 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.appcompat.widget.SwitchCompat.CHECKED_STATE_SET;
                    api.android.view.View.mergeDrawableStates(oA1, o0);
                case 2:
                    return oA1;
            }
        }
    }

    /** onDraw(Landroid/graphics/Canvas;)V */
    public static void onDraw(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$onDraw(arg1);
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o1).getPadding(o0);
                    block = 3; continue;
                case 2:
                    ((api.android.graphics.Rect) o0).setEmpty();
                case 3:
                    i2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTop;
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchBottom;
                    i4 = ((api.android.graphics.Rect) o0).top;
                    i2 = i2 + i4;
                    i4 = ((api.android.graphics.Rect) o0).bottom;
                    i3 = i3 - i4;
                    o4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSplitTrack;
                    if (i5 == 0) { block = 7; continue; }
                case 5:
                    if (o4 == null) { block = 7; continue; }
                case 6:
                    o5 = api.androidx.appcompat.widget.DrawableUtils.getOpticalBounds(o4);
                    ((api.android.graphics.drawable.Drawable) o4).copyBounds(o0);
                    i6 = ((api.android.graphics.Rect) o0).left;
                    i7 = ((api.android.graphics.Rect) o5).left;
                    i6 = i6 + i7;
                    ((api.android.graphics.Rect) o0).left = i6;
                    i6 = ((api.android.graphics.Rect) o0).right;
                    i5 = ((api.android.graphics.Rect) o5).right;
                    i6 = i6 - i5;
                    ((api.android.graphics.Rect) o0).right = i6;
                    i5 = ((api.android.graphics.Canvas) arg1).save();
                    o6 = api.android.graphics.Region$Op.DIFFERENCE;
                    ((api.android.graphics.Canvas) arg1).clipRect(o0, o6);
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i5);
                    block = 8; continue;
                case 7:
                    ((api.android.graphics.drawable.Drawable) o1).draw(arg1);
                case 8:
                    i0 = ((api.android.graphics.Canvas) arg1).save();
                    if (o4 == null) { block = 10; continue; }
                case 9:
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                case 10:
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) self).getTargetCheckedState();
                    if (i1 == 0) { block = 12; continue; }
                case 11:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOnLayout;
                    block = 13; continue;
                case 12:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOffLayout;
                case 13:
                    if (o1 == null) { block = 20; continue; }
                case 14:
                    o5 = ((api.android.view.View) self).getDrawableState();
                    o6 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextColors;
                    if (o6 == null) { block = 16; continue; }
                case 15:
                    o7 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    i8 = 0;
                    o8 = null;
                    i6 = ((api.android.content.res.ColorStateList) o6).getColorForState(o5, i8);
                    ((api.android.graphics.Paint) o7).setColor(i6);
                case 16:
                    o6 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    ((api.android.text.TextPaint) o6).drawableState = o5;
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    o4 = ((api.android.graphics.drawable.Drawable) o4).getBounds();
                    i5 = ((api.android.graphics.Rect) o4).left;
                    i4 = ((api.android.graphics.Rect) o4).right;
                    i5 = i5 + i4;
                    block = 19; continue;
                case 18:
                    i5 = ((api.android.view.View) self).getWidth();
                case 19:
                    i5 = i5 / 2;
                    i4 = ((api.android.text.Layout) o1).getWidth();
                    i4 = i4 / 2;
                    i5 = i5 - i4;
                    i2 = i2 + i3;
                    i2 = i2 / 2;
                    i3 = ((api.android.text.Layout) o1).getHeight();
                    i3 = i3 / 2;
                    i2 = i2 - i3;
                    i3 = Float.floatToRawIntBits((float) i5);
                    i2 = Float.floatToRawIntBits((float) i2);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i2));
                    ((api.android.text.Layout) o1).draw(arg1);
                case 20:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i0);
                    return;
            }
        }
    }

    /** onEmojiCompatInitializedForSwitchText()V */
    public static void onEmojiCompatInitializedForSwitchText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
        ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOnInternal(o0);
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
        ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOffInternal(o0);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** onInitializeAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onInitializeAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.view.View) self).$parent$onInitializeAccessibilityEvent(arg1);
        o0 = "android.widget.Switch";
        ((api.android.view.accessibility.AccessibilityRecord) arg1).setClassName(o0);
        return;
    }

    /** onInitializeAccessibilityNodeInfo(Landroid/view/accessibility/AccessibilityNodeInfo;)V */
    public static void onInitializeAccessibilityNodeInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onInitializeAccessibilityNodeInfo(arg1);
                    o0 = "android.widget.Switch";
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setClassName(o0);
                    i0 = api.android.os.Build$VERSION.SDK_INT;
                    i1 = 30;
                    if (i0 >= i1) { block = 8; continue; }
                case 1:
                    i0 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
                case 4:
                    i1 = api.android.text.TextUtils.isEmpty(o0);
                    if (i1 != 0) { block = 8; continue; }
                case 5:
                    o1 = ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).getText();
                    i2 = api.android.text.TextUtils.isEmpty(o1);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setText(o0);
                    block = 8; continue;
                case 7:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append$3(o1);
                    i1 = 32;
                    ((api.java.lang.StringBuilder) o2).append$2(i1);
                    ((api.java.lang.StringBuilder) o2).append$3(o0);
                    ((api.android.view.accessibility.AccessibilityNodeInfo) arg1).setText(o2);
                case 8:
                    return;
            }
        }
    }

    /** onLayout(ZIIII)V */
    public static void onLayout(Object self, int arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null, oA2 = null, oA3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onLayout(arg1, arg2, arg3, arg4, arg5);
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    arg2 = 0;
                    oA2 = null;
                    if (oA1 == null) { block = 5; continue; }
                case 1:
                    oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    oA3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (oA3 == null) { block = 3; continue; }
                case 2:
                    ((api.android.graphics.drawable.Drawable) oA3).getPadding(oA1);
                    block = 4; continue;
                case 3:
                    ((api.android.graphics.Rect) oA1).setEmpty();
                case 4:
                    oA3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    oA3 = api.androidx.appcompat.widget.DrawableUtils.getOpticalBounds(oA3);
                    arg4 = ((api.android.graphics.Rect) oA3).left;
                    arg5 = ((api.android.graphics.Rect) oA1).left;
                    arg4 = arg4 - arg5;
                    arg4 = api.java.lang.Math.max(arg2, arg4);
                    arg3 = ((api.android.graphics.Rect) oA3).right;
                    arg1 = ((api.android.graphics.Rect) oA1).right;
                    arg3 = arg3 - arg1;
                    arg2 = api.java.lang.Math.max(arg2, arg3);
                    block = 6; continue;
                case 5:
                    arg4 = arg2;
                case 6:
                    arg1 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.android.view.View) self).getPaddingLeft();
                    arg1 = arg1 + arg4;
                    arg3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth;
                    arg3 = arg3 + arg1;
                    arg3 = arg3 - arg4;
                    arg3 = arg3 - arg2;
                    block = 9; continue;
                case 8:
                    arg1 = ((api.android.view.View) self).getWidth();
                    arg3 = ((api.android.view.View) self).getPaddingRight();
                    arg1 = arg1 - arg3;
                    arg3 = arg1 - arg2;
                    arg1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth;
                    arg1 = arg3 - arg1;
                    arg1 = arg1 + arg4;
                    arg1 = arg1 + arg2;
                case 9:
                    arg2 = ((api.android.widget.TextView) self).getGravity();
                    arg2 = arg2 & 112;
                    arg4 = 16;
                    if (arg2 == arg4) { block = 14; continue; }
                case 10:
                    arg4 = 80;
                    if (arg2 == arg4) { block = 13; continue; }
                case 11:
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    arg4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchHeight;
                case 12:
                    arg4 = arg4 + arg2;
                    block = 15; continue;
                case 13:
                    arg2 = ((api.android.view.View) self).getHeight();
                    arg4 = ((api.android.view.View) self).getPaddingBottom();
                    arg4 = arg2 - arg4;
                    arg2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchHeight;
                    arg2 = arg4 - arg2;
                    block = 15; continue;
                case 14:
                    arg2 = ((api.android.view.View) self).getPaddingTop();
                    arg4 = ((api.android.view.View) self).getHeight();
                    arg2 = arg2 + arg4;
                    arg4 = ((api.android.view.View) self).getPaddingBottom();
                    arg2 = arg2 - arg4;
                    arg2 = arg2 / 2;
                    arg4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchHeight;
                    arg5 = arg4 / 2;
                    arg2 = arg2 - arg5;
                    block = 12; continue;
                case 15:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchLeft = arg1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTop = arg2;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchBottom = arg4;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchRight = arg3;
                    return;
            }
        }
    }

    /** onMeasure(II)V */
    public static void onMeasure(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOnLayout;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOnTransformed;
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).makeLayout(o0);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mOnLayout = o0;
                case 3:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOffLayout;
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOffTransformed;
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).makeLayout(o0);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mOffLayout = o0;
                case 5:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTempRect;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.android.graphics.drawable.Drawable) o1).getPadding(o0);
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    i1 = ((api.android.graphics.drawable.Drawable) o1).getIntrinsicWidth();
                    i3 = ((api.android.graphics.Rect) o0).left;
                    i1 = i1 - i3;
                    i3 = ((api.android.graphics.Rect) o0).right;
                    i1 = i1 - i3;
                    o3 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicHeight();
                    block = 8; continue;
                case 7:
                    i1 = i2;
                    i3 = i1;
                case 8:
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOnLayout;
                    i4 = ((api.android.text.Layout) o4).getWidth();
                    o5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mOffLayout;
                    i5 = ((api.android.text.Layout) o5).getWidth();
                    i4 = api.java.lang.Math.max(i4, i5);
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTextPadding;
                    i5 = i5 * 2;
                    i4 = i4 + i5;
                    block = 11; continue;
                case 10:
                    i4 = i2;
                case 11:
                    i1 = api.java.lang.Math.max(i4, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbWidth = i1;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    ((api.android.graphics.drawable.Drawable) o1).getPadding(o0);
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    i2 = ((api.android.graphics.drawable.Drawable) o1).getIntrinsicHeight();
                    block = 14; continue;
                case 13:
                    ((api.android.graphics.Rect) o0).setEmpty();
                case 14:
                    i1 = ((api.android.graphics.Rect) o0).left;
                    i0 = ((api.android.graphics.Rect) o0).right;
                    o4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o4 == null) { block = 16; continue; }
                case 15:
                    o4 = api.androidx.appcompat.widget.DrawableUtils.getOpticalBounds(o4);
                    i5 = ((api.android.graphics.Rect) o4).left;
                    i1 = api.java.lang.Math.max(i1, i5);
                    i4 = ((api.android.graphics.Rect) o4).right;
                    i0 = api.java.lang.Math.max(i0, i4);
                case 16:
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mEnforceSwitchWidth;
                    if (i4 == 0) { block = 18; continue; }
                case 17:
                    i4 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchMinWidth;
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbWidth;
                    i5 = i5 * 2;
                    i5 = i5 + i1;
                    i5 = i5 + i0;
                    i0 = api.java.lang.Math.max(i4, i5);
                    block = 19; continue;
                case 18:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchMinWidth;
                case 19:
                    i1 = api.java.lang.Math.max(i2, i3);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchWidth = i0;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchHeight = i1;
                    ((api.android.view.View) self).$parent$onMeasure(arg1, arg2);
                    arg1 = ((api.android.view.View) self).getMeasuredHeight();
                    if (arg1 >= i1) { block = 21; continue; }
                case 20:
                    arg1 = ((api.android.view.View) self).getMeasuredWidthAndState();
                    ((api.android.view.View) self).setMeasuredDimension(arg1, i1);
                case 21:
                    return;
            }
        }
    }

    /** onPopulateAccessibilityEvent(Landroid/view/accessibility/AccessibilityEvent;)V */
    public static void onPopulateAccessibilityEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.view.View) self).$parent$onPopulateAccessibilityEvent(arg1);
                    i0 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
                    block = 3; continue;
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    arg1 = ((api.android.view.accessibility.AccessibilityRecord) arg1).getText();
                    ((api.java.util.List) arg1).add(o0);
                case 5:
                    return;
            }
        }
    }

    /** onTouchEvent(Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).addMovement(arg1);
                    i0 = ((api.android.view.MotionEvent) arg1).getActionMasked();
                    i1 = 1;
                    if (i0 == 0) { block = 24; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i1) { block = 21; continue; }
                case 2:
                    if (i0 == i2) { block = 5; continue; }
                case 3:
                    i3 = 3;
                    if (i0 == i3) { block = 21; continue; }
                case 4:
                    block = 27; continue;
                case 5:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode;
                    if (i0 == i1) { block = 18; continue; }
                case 6:
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    block = 27; continue;
                case 8:
                    iA1 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getThumbScrollRange();
                    i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mTouchX);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) - Float.intBitsToFloat(i2));
                    i3 = 0x3f800000;
                    i4 = 0;
                    o4 = null;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i0 = Float.floatToRawIntBits((float) i0);
                    i2 = Float.floatToRawIntBits(Float.intBitsToFloat(i2) / Float.intBitsToFloat(i0));
                    block = 13; continue;
                case 10:
                    i0 = bridge.Runtime.cmpl(Float.intBitsToFloat(i2), Float.intBitsToFloat(i4));
                    if (i0 <= 0) { block = 12; continue; }
                case 11:
                    i2 = i3;
                    block = 13; continue;
                case 12:
                    i0 = -1082130432;
                    i2 = i0;
                case 13:
                    i0 = api.androidx.appcompat.widget.ViewUtils.isLayoutRtl(self);
                    if (i0 == 0) { block = 15; continue; }
                case 14:
                    i2 = Float.floatToRawIntBits(-Float.intBitsToFloat(i2));
                case 15:
                    i0 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) + Float.intBitsToFloat(i2));
                    i0 = Float.floatToRawIntBits(api.androidx.appcompat.widget.SwitchCompat.constrain(Float.intBitsToFloat(i0), Float.intBitsToFloat(i4), Float.intBitsToFloat(i3)));
                    i2 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition);
                    i2 = bridge.Runtime.cmpl(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchX = Float.intBitsToFloat(iA1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbPosition(Float.intBitsToFloat(i0));
                case 17:
                    return i1;
                case 18:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i3 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i4 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mTouchX);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchSlop;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 > 0) { block = 20; continue; }
                case 19:
                    i4 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.SwitchCompat) self).mTouchY);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) - Float.intBitsToFloat(i4));
                    i4 = Float.floatToRawIntBits(api.java.lang.Math.abs(Float.intBitsToFloat(i4)));
                    i5 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchSlop;
                    i5 = Float.floatToRawIntBits((float) i5);
                    i4 = bridge.Runtime.cmpl(Float.intBitsToFloat(i4), Float.intBitsToFloat(i5));
                    if (i4 <= 0) { block = 27; continue; }
                case 20:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode = i2;
                    arg1 = ((api.android.view.View) self).getParent();
                    ((api.android.view.ViewParent) arg1).requestDisallowInterceptTouchEvent(i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchX = Float.intBitsToFloat(i0);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchY = Float.intBitsToFloat(i3);
                    return i1;
                case 21:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode;
                    if (i0 != i2) { block = 23; continue; }
                case 22:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).stopDrag(arg1);
                    ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return i1;
                case 23:
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode = i0;
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mVelocityTracker;
                    ((api.android.view.VelocityTracker) o0).clear();
                    block = 27; continue;
                case 24:
                    i0 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getX());
                    i2 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg1).getY());
                    i3 = ((api.android.view.View) self).isEnabled();
                    if (i3 == 0) { block = 27; continue; }
                case 25:
                    i3 = ((api.androidx.appcompat.widget.SwitchCompat) self).hitThumb(Float.intBitsToFloat(i0), Float.intBitsToFloat(i2));
                    if (i3 == 0) { block = 27; continue; }
                case 26:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchMode = i1;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchX = Float.intBitsToFloat(i0);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTouchY = Float.intBitsToFloat(i2);
                case 27:
                    iA1 = ((api.android.view.View) self).$parent$onTouchEvent(arg1);
                    return iA1;
            }
        }
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        ((api.android.widget.TextView) self).$parent$setAllCaps(arg1);
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setAllCaps(arg1);
        return;
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.widget.CompoundButton) self).$parent$setChecked(arg1);
                    arg1 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setOnStateDescriptionOnRAndAbove();
                    block = 3; continue;
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setOffStateDescriptionOnRAndAbove();
                case 3:
                    o0 = ((api.android.view.View) self).getWindowToken();
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    i0 = ((api.android.view.View) self).isLaidOut();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).animateThumbToCheckedState(arg1);
                    block = 10; continue;
                case 6:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).cancelPositionAnimator();
                    if (arg1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = 0x3f800000;
                    block = 9; continue;
                case 8:
                    arg1 = 0;
                    oA1 = null;
                case 9:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbPosition(Float.intBitsToFloat(arg1));
                case 10:
                    return;
            }
        }
    }

    /** setCustomSelectionActionModeCallback(Landroid/view/ActionMode$Callback;)V */
    public static void setCustomSelectionActionModeCallback(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.core.widget.TextViewCompat.wrapCustomSelectionActionModeCallback(self, arg1);
        ((api.android.widget.TextView) self).$parent$setCustomSelectionActionModeCallback(arg1);
        return;
    }

    /** setEmojiCompatEnabled(Z)V */
    public static void setEmojiCompatEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).setEnabled(arg1);
        oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
        ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOnInternal(oA1);
        oA1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
        ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOffInternal(oA1);
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setEnforceSwitchWidth(Z)V */
    public static void setEnforceSwitchWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).mEnforceSwitchWidth = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setFilters([Landroid/text/InputFilter;)V */
    public static void setFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).getEmojiTextViewHelper();
        arg1 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) o0).getFilters(arg1);
        ((api.android.widget.TextView) self).$parent$setFilters(arg1);
        return;
    }

    /** setShowText(Z)V */
    public static void setShowText(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText;
                    if (i0 == arg1) { block = 3; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mShowText = arg1;
                    ((api.android.view.View) self).requestLayout();
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setupEmojiCompatLoadCallback();
                case 3:
                    return;
            }
        }
    }

    /** setSplitTrack(Z)V */
    public static void setSplitTrack(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).mSplitTrack = arg1;
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setSwitchMinWidth(I)V */
    public static void setSwitchMinWidth(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchMinWidth = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setSwitchPadding(I)V */
    public static void setSwitchPadding(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchPadding = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setSwitchTextAppearance(Landroid/content/Context;I)V */
    public static void setSwitchTextAppearance(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.appcompat.R$styleable.TextAppearance;
                    arg1 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(arg1, arg2, o0);
                    arg2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textColor;
                    oA2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getColorStateList(arg2);
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextColors = oA2;
                    block = 3; continue;
                case 2:
                    oA2 = ((api.android.widget.TextView) self).getTextColors();
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTextColors = oA2;
                case 3:
                    arg2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textSize;
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getDimensionPixelSize(arg2, i0);
                    if (arg2 == 0) { block = 6; continue; }
                case 4:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    i1 = Float.floatToRawIntBits(((api.android.graphics.Paint) o1).getTextSize());
                    i1 = bridge.Runtime.cmpl(Float.intBitsToFloat(arg2), Float.intBitsToFloat(i1));
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    ((api.android.graphics.Paint) o1).setTextSize(Float.intBitsToFloat(arg2));
                    ((api.android.view.View) self).requestLayout();
                case 6:
                    arg2 = api.androidx.appcompat.R$styleable.TextAppearance_android_typeface;
                    i1 = -1;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(arg2, i1);
                    i2 = api.androidx.appcompat.R$styleable.TextAppearance_android_textStyle;
                    i1 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getInt(i2, i1);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchTypefaceByIndex(arg2, i1);
                    arg2 = api.androidx.appcompat.R$styleable.TextAppearance_textAllCaps;
                    arg2 = ((api.androidx.appcompat.widget.TintTypedArray) arg1).getBoolean(arg2, i0);
                    if (arg2 == 0) { block = 8; continue; }
                case 7:
                    oA2 = api.androidx.appcompat.text.AllCapsTransformationMethod.$allocate();
                    o0 = ((api.android.view.View) self).getContext();
                    ((api.androidx.appcompat.text.AllCapsTransformationMethod) oA2).$init(o0);
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTransformationMethod = oA2;
                    block = 9; continue;
                case 8:
                    arg2 = 0;
                    oA2 = null;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mSwitchTransformationMethod = oA2;
                case 9:
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOn;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOnInternal(oA2);
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextOff;
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOffInternal(oA2);
                    ((api.androidx.appcompat.widget.TintTypedArray) arg1).recycle();
                    return;
            }
        }
    }

    /** setSwitchTypeface(Landroid/graphics/Typeface;)V */
    public static void setSwitchTypeface(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    o0 = ((api.android.graphics.Paint) o0).getTypeface();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    o0 = ((api.android.graphics.Paint) o0).getTypeface();
                    i0 = ((api.android.graphics.Typeface) o0).$equals(arg1);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    o0 = ((api.android.graphics.Paint) o0).getTypeface();
                    if (o0 != null) { block = 5; continue; }
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    ((api.android.graphics.Paint) o0).setTypeface(arg1);
                    ((api.android.view.View) self).requestLayout();
                    ((api.android.view.View) self).invalidate();
                case 5:
                    return;
            }
        }
    }

    /** setSwitchTypeface(Landroid/graphics/Typeface;I)V */
    public static void setSwitchTypeface$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    if (arg2 <= 0) { block = 12; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.android.graphics.Typeface.defaultFromStyle(arg2);
                    block = 4; continue;
                case 3:
                    arg1 = api.android.graphics.Typeface.create(arg1, arg2);
                case 4:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchTypeface(arg1);
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    iA1 = ((api.android.graphics.Typeface) arg1).getStyle();
                    block = 7; continue;
                case 6:
                    iA1 = i1;
                case 7:
                    iA1 = ~iA1;
                    iA1 = iA1 & arg2;
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    i2 = iA1 & 1;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    i1 = 1;
                case 9:
                    ((api.android.graphics.Paint) oA2).setFakeBoldText(i1);
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    iA1 = iA1 & 2;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    i0 = -1098907648;
                case 11:
                    ((api.android.graphics.Paint) oA2).setTextSkewX(Float.intBitsToFloat(i0));
                    block = 13; continue;
                case 12:
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    ((api.android.graphics.Paint) oA2).setFakeBoldText(i1);
                    oA2 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTextPaint;
                    ((api.android.graphics.Paint) oA2).setTextSkewX(Float.intBitsToFloat(i0));
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setSwitchTypeface(arg1);
                case 13:
                    return;
            }
        }
    }

    /** setTextOff(Ljava/lang/CharSequence;)V */
    public static void setTextOff(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOffInternal(arg1);
                    ((api.android.view.View) self).requestLayout();
                    iA1 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setOffStateDescriptionOnRAndAbove();
                case 2:
                    return;
            }
        }
    }

    /** setTextOn(Ljava/lang/CharSequence;)V */
    public static void setTextOn(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setTextOnInternal(arg1);
                    ((api.android.view.View) self).requestLayout();
                    iA1 = ((api.android.widget.CompoundButton) self).isChecked();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).setOnStateDescriptionOnRAndAbove();
                case 2:
                    return;
            }
        }
    }

    /** setThumbDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setThumbDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                case 4:
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setThumbPosition(F)V */
    public static void setThumbPosition(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbPosition = Float.intBitsToFloat(bits1);
        ((api.android.view.View) self).invalidate();
        return;
    }

    /** setThumbResource(I)V */
    public static void setThumbResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.SwitchCompat) self).setThumbDrawable(oA1);
        return;
    }

    /** setThumbTextPadding(I)V */
    public static void setThumbTextPadding(Object self, int arg1) throws Throwable {
        ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTextPadding = arg1;
        ((api.android.view.View) self).requestLayout();
        return;
    }

    /** setThumbTintList(Landroid/content/res/ColorStateList;)V */
    public static void setThumbTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTint = iA1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).applyThumbTint();
        return;
    }

    /** setThumbTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setThumbTintMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mHasThumbTintMode = iA1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).applyThumbTint();
        return;
    }

    /** setTrackDrawable(Landroid/graphics/drawable/Drawable;)V */
    public static void setTrackDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 2:
                    ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable = arg1;
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(self);
                case 4:
                    ((api.android.view.View) self).requestLayout();
                    return;
            }
        }
    }

    /** setTrackResource(I)V */
    public static void setTrackResource(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.android.view.View) self).getContext();
        oA1 = api.androidx.appcompat.content.res.AppCompatResources.getDrawable(o0, arg1);
        ((api.androidx.appcompat.widget.SwitchCompat) self).setTrackDrawable(oA1);
        return;
    }

    /** setTrackTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTrackTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTint = iA1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).applyTrackTint();
        return;
    }

    /** setTrackTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTrackTintMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).mHasTrackTintMode = iA1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).applyTrackTint();
        return;
    }

    /** toggle()V */
    public static void toggle(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.android.widget.CompoundButton) self).isChecked();
        i0 = i0 ^ 1;
        ((api.androidx.appcompat.widget.SwitchCompat) self).setChecked(i0);
        return;
    }

    /** verifyDrawable(Landroid/graphics/drawable/Drawable;)Z */
    public static int verifyDrawable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.android.widget.CompoundButton) self).$parent$verifyDrawable(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mThumbDrawable;
                    if (arg1 == o0) { block = 5; continue; }
                case 2:
                    o0 = ((api.androidx.appcompat.widget.SwitchCompat) self).mTrackDrawable;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }
}
