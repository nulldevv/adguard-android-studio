package lowered.androidx.appcompat.widget;

/** AppCompatSeekBarHelper.java (androidx.appcompat.widget.AppCompatSeekBarHelper) */
public final class AppCompatSeekBarHelper {
    public boolean mHasTickMarkTint;
    public boolean mHasTickMarkTintMode;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mTickMark;
    /** Landroid/content/res/ColorStateList; */
    public Object mTickMarkTintList;
    /** Landroid/graphics/PorterDuff$Mode; */
    public Object mTickMarkTintMode;
    /** Landroid/widget/SeekBar; */
    public Object mView;

    /** <init>(Landroid/widget/SeekBar;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).$init(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintList = o0;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTint = i0;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTintMode = i0;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView = arg1;
        return;
    }

    /** applyTickMarkTint()V */
    public static void applyTickMarkTint(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    if (o0 == null) { block = 9; continue; }
                case 1:
                    i1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTint;
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTintMode;
                    if (i1 == 0) { block = 9; continue; }
                case 3:
                    o0 = ((api.android.graphics.drawable.Drawable) o0).mutate();
                    o0 = api.androidx.core.graphics.drawable.DrawableCompat.wrap(o0);
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark = o0;
                    i1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTint;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintList;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o1);
                case 5:
                    i0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTintMode;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintMode(o0, o1);
                case 7:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    i0 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                case 9:
                    return;
            }
        }
    }

    /** drawTickMarks(Landroid/graphics/Canvas;)V */
    public static void drawTickMarks(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    if (o0 == null) { block = 11; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i0 = ((api.android.widget.ProgressBar) o0).getMax();
                    i1 = 1;
                    if (i0 <= i1) { block = 11; continue; }
                case 2:
                    o2 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    i2 = ((api.android.graphics.drawable.Drawable) o2).getIntrinsicWidth();
                    o3 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    i3 = ((api.android.graphics.drawable.Drawable) o3).getIntrinsicHeight();
                    if (i2 < 0) { block = 4; continue; }
                case 3:
                    i2 = i2 / 2;
                    block = 5; continue;
                case 4:
                    i2 = i1;
                case 5:
                    if (i3 < 0) { block = 7; continue; }
                case 6:
                    i1 = i3 / 2;
                case 7:
                    o3 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    i4 = -i2;
                    i5 = -i1;
                    ((api.android.graphics.drawable.Drawable) o3).setBounds(i4, i5, i2, i1);
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i1 = ((api.android.view.View) o1).getWidth();
                    o2 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i2 = ((api.android.view.View) o2).getPaddingLeft();
                    i1 = i1 - i2;
                    o2 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i2 = ((api.android.view.View) o2).getPaddingRight();
                    i1 = i1 - i2;
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = Float.floatToRawIntBits((float) i0);
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i2 = ((api.android.graphics.Canvas) arg1).save();
                    o3 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i3 = ((api.android.view.View) o3).getPaddingLeft();
                    i3 = Float.floatToRawIntBits((float) i3);
                    o4 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i4 = ((api.android.view.View) o4).getHeight();
                    i4 = i4 / 2;
                    i4 = Float.floatToRawIntBits((float) i4);
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    i3 = 0;
                    o3 = null;
                case 8:
                    if (i3 > i0) { block = 10; continue; }
                case 9:
                    o4 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    ((api.android.graphics.drawable.Drawable) o4).draw(arg1);
                    i4 = 0;
                    o4 = null;
                    ((api.android.graphics.Canvas) arg1).translate(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    i3 = i3 + 1;
                    block = 8; continue;
                case 10:
                    ((api.android.graphics.Canvas) arg1).restoreToCount(i2);
                case 11:
                    return;
            }
        }
    }

    /** drawableStateChanged()V */
    public static void drawableStateChanged(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = ((api.android.graphics.drawable.Drawable) o0).isStateful();
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    o1 = ((api.android.view.View) o1).getDrawableState();
                    i1 = ((api.android.graphics.drawable.Drawable) o0).setState(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    ((api.android.view.View) o1).invalidateDrawable(o0);
                case 4:
                    return;
            }
        }
    }

    /** getTickMark()Landroid/graphics/drawable/Drawable; */
    public static Object getTickMark(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
        return o0;
    }

    /** getTickMarkTintList()Landroid/content/res/ColorStateList; */
    public static Object getTickMarkTintList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintList;
        return o0;
    }

    /** getTickMarkTintMode()Landroid/graphics/PorterDuff$Mode; */
    public static Object getTickMarkTintMode(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode;
        return o0;
    }

    /** jumpDrawablesToCurrentState()V */
    public static void jumpDrawablesToCurrentState(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.graphics.drawable.Drawable) o0).jumpToCurrentState();
                case 2:
                    return;
            }
        }
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, oA2 = null;
        int i1 = 0, i2 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.appcompat.widget.AppCompatProgressBarHelper) self).$parent$loadFromAttributes(arg1, arg2);
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar;
                    i2 = 0;
                    o2 = null;
                    o0 = api.androidx.appcompat.widget.TintTypedArray.obtainStyledAttributes(o0, arg1, o1, arg2, i2);
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    o2 = ((api.android.view.View) o1).getContext();
                    o3 = api.androidx.appcompat.R$styleable.AppCompatSeekBar;
                    o5 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getWrappedTypeArray();
                    i7 = 0;
                    o7 = null;
                    o4 = arg1;
                    i6 = arg2;
                    api.androidx.core.view.ViewCompat.saveAttributeDataForStyleable(o1, o2, o3, o4, o5, i6, i7);
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_android_thumb;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawableIfKnown(iA1);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    oA2 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    ((api.android.widget.AbsSeekBar) oA2).setThumb(arg1);
                case 2:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_tickMark;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getDrawable(iA1);
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).setTickMark(arg1);
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTintMode;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                    arg2 = 1;
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTintMode;
                    i1 = -1;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getInt(iA1, i1);
                    o1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode;
                    arg1 = api.androidx.appcompat.widget.DrawableUtils.parseTintMode(iA1, o1);
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode = arg1;
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTintMode = arg2;
                case 4:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTint;
                    iA1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).hasValue(iA1);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    iA1 = api.androidx.appcompat.R$styleable.AppCompatSeekBar_tickMarkTint;
                    arg1 = ((api.androidx.appcompat.widget.TintTypedArray) o0).getColorStateList(iA1);
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintList = arg1;
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTint = arg2;
                case 6:
                    ((api.androidx.appcompat.widget.TintTypedArray) o0).recycle();
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).applyTickMarkTint();
                    return;
            }
        }
    }

    /** setTickMark(Landroid/graphics/drawable/Drawable;)V */
    public static void setTickMark(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    ((api.android.graphics.drawable.Drawable) o0).setCallback(o1);
                case 2:
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMark = arg1;
                    if (arg1 == null) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    ((api.android.graphics.drawable.Drawable) arg1).setCallback(o0);
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    i0 = ((api.android.view.View) o0).getLayoutDirection();
                    api.androidx.core.graphics.drawable.DrawableCompat.setLayoutDirection(arg1, i0);
                    i0 = ((api.android.graphics.drawable.Drawable) arg1).isStateful();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getDrawableState();
                    ((api.android.graphics.drawable.Drawable) arg1).setState(o0);
                case 5:
                    ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).applyTickMarkTint();
                case 6:
                    arg1 = ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mView;
                    ((api.android.view.View) arg1).invalidate();
                    return;
            }
        }
    }

    /** setTickMarkTintList(Landroid/content/res/ColorStateList;)V */
    public static void setTickMarkTintList(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintList = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTint = iA1;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).applyTickMarkTint();
        return;
    }

    /** setTickMarkTintMode(Landroid/graphics/PorterDuff$Mode;)V */
    public static void setTickMarkTintMode(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mTickMarkTintMode = arg1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).mHasTickMarkTintMode = iA1;
        ((api.androidx.appcompat.widget.AppCompatSeekBarHelper) self).applyTickMarkTint();
        return;
    }
}
