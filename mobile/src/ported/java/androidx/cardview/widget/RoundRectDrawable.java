package androidx.cardview.widget;

/** RoundRectDrawable.java */
class RoundRectDrawable extends android.graphics.drawable.Drawable {
    private android.content.res.ColorStateList mBackground;
    private final android.graphics.RectF mBoundsF;
    private final android.graphics.Rect mBoundsI;
    private boolean mInsetForPadding;
    private boolean mInsetForRadius;
    private float mPadding;
    private final android.graphics.Paint mPaint;
    private float mRadius;
    private android.content.res.ColorStateList mTint;
    private android.graphics.PorterDuffColorFilter mTintFilter;
    private android.graphics.PorterDuff.Mode mTintMode;

    public RoundRectDrawable(android.content.res.ColorStateList colorStateList, float value) {
        super();
        this.mInsetForPadding = false;
        this.mInsetForRadius = true;
        android.graphics.PorterDuff.Mode mode = android.graphics.PorterDuff.Mode.SRC_IN;
        this.mTintMode = mode;
        this.mRadius = value;
        android.graphics.Paint paint = new android.graphics.Paint(5);
        this.mPaint = paint;
        this.setBackground(colorStateList);
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.mBoundsF = rectF;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mBoundsI = rect;
    }

    private android.graphics.PorterDuffColorFilter createTintFilter(android.content.res.ColorStateList colorStateList, android.graphics.PorterDuff.Mode mode) {
        if (colorStateList == null) {
            return null;
        }
        if (mode != null) {
            int[] array = this.getState();
            int value = colorStateList.getColorForState(array, 0);
            return new android.graphics.PorterDuffColorFilter(value, mode);
        }
        return null;
    }

    private void setBackground(android.content.res.ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.mBackground = colorStateList;
            android.graphics.Paint paint = this.mPaint;
            int[] array = this.getState();
            android.content.res.ColorStateList colorStateList2 = this.mBackground;
            int value = colorStateList2.getDefaultColor();
            int value2 = colorStateList.getColorForState(array, value);
            paint.setColor(value2);
            return;
        }
        android.content.res.ColorStateList colorStateList3 = android.content.res.ColorStateList.valueOf(0);
        this.mBackground = colorStateList3;
        android.graphics.Paint paint2 = this.mPaint;
        int[] array2 = this.getState();
        android.content.res.ColorStateList colorStateList4 = this.mBackground;
        int value3 = colorStateList4.getDefaultColor();
        int value4 = colorStateList3.getColorForState(array2, value3);
        paint2.setColor(value4);
    }

    private void updateBounds(android.graphics.Rect rect) {
        if (rect != null) {
            android.graphics.RectF rectF = this.mBoundsF;
            int value = rect.left;
            float value2 = (float) value;
            int value3 = rect.top;
            float value4 = (float) value3;
            int value5 = rect.right;
            float value6 = (float) value5;
            int value7 = rect.bottom;
            float value8 = (float) value7;
            rectF.set(value2, value4, value6, value8);
            android.graphics.Rect rect2 = this.mBoundsI;
            rect2.set(rect);
            boolean flag = this.mInsetForPadding;
            if (!flag) {
                return;
            }
            float value9 = this.mPadding;
            float value10 = this.mRadius;
            boolean flag2 = this.mInsetForRadius;
            float value11 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(value9, value10, flag2);
            float value12 = this.mPadding;
            float value13 = this.mRadius;
            boolean flag3 = this.mInsetForRadius;
            float value14 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(value12, value13, flag3);
            android.graphics.Rect rect3 = this.mBoundsI;
            double value15 = (double) value14;
            double value16 = Math.ceil(value15);
            int value17 = (int) value16;
            double value18 = (double) value11;
            double value19 = Math.ceil(value18);
            int value20 = (int) value19;
            rect3.inset(value17, value20);
            android.graphics.RectF rectF2 = this.mBoundsF;
            android.graphics.Rect rect4 = this.mBoundsI;
            rectF2.set(rect4);
            return;
        }
        android.graphics.Rect rect5 = this.getBounds();
        android.graphics.RectF rectF3 = this.mBoundsF;
        int value21 = rect5.left;
        float value22 = (float) value21;
        int value23 = rect5.top;
        float value24 = (float) value23;
        int value25 = rect5.right;
        float value26 = (float) value25;
        int value27 = rect5.bottom;
        float value28 = (float) value27;
        rectF3.set(value22, value24, value26, value28);
        android.graphics.Rect rect6 = this.mBoundsI;
        rect6.set(rect5);
        boolean flag4 = this.mInsetForPadding;
        if (!flag4) {
            return;
        }
        float value29 = this.mPadding;
        float value30 = this.mRadius;
        boolean flag5 = this.mInsetForRadius;
        float value31 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateVerticalPadding(value29, value30, flag5);
        float value32 = this.mPadding;
        float value33 = this.mRadius;
        boolean flag6 = this.mInsetForRadius;
        float value34 = androidx.cardview.widget.RoundRectDrawableWithShadow.calculateHorizontalPadding(value32, value33, flag6);
        android.graphics.Rect rect7 = this.mBoundsI;
        double value35 = (double) value34;
        double value36 = Math.ceil(value35);
        int value37 = (int) value36;
        double value38 = (double) value31;
        double value39 = Math.ceil(value38);
        int value40 = (int) value39;
        rect7.inset(value37, value40);
        android.graphics.RectF rectF4 = this.mBoundsF;
        android.graphics.Rect rect8 = this.mBoundsI;
        rectF4.set(rect8);
    }

    public void draw(android.graphics.Canvas canvas) {
        android.graphics.Paint paint = this.mPaint;
        android.graphics.PorterDuffColorFilter porterDuffColorFilter = this.mTintFilter;
        if (porterDuffColorFilter == null) {
            android.graphics.RectF rectF = this.mBoundsF;
            float value = this.mRadius;
            canvas.drawRoundRect(rectF, value, value, paint);
            if (0 == 0) {
                return;
            }
            paint.setColorFilter((android.graphics.ColorFilter) null);
            return;
        }
        android.graphics.ColorFilter colorFilter = paint.getColorFilter();
        if (colorFilter != null) {
            android.graphics.RectF rectF2 = this.mBoundsF;
            float value2 = this.mRadius;
            canvas.drawRoundRect(rectF2, value2, value2, paint);
            if (0 == 0) {
                return;
            }
            paint.setColorFilter((android.graphics.ColorFilter) null);
            return;
        }
        android.graphics.PorterDuffColorFilter porterDuffColorFilter2 = this.mTintFilter;
        paint.setColorFilter((android.graphics.ColorFilter) porterDuffColorFilter2);
        android.graphics.RectF rectF3 = this.mBoundsF;
        float value3 = this.mRadius;
        canvas.drawRoundRect(rectF3, value3, value3, paint);
        if (1 == 0) {
            return;
        }
        paint.setColorFilter((android.graphics.ColorFilter) null);
    }

    public android.content.res.ColorStateList getColor() {
        return this.mBackground;
    }

    public int getOpacity() {
        return -3;
    }

    public void getOutline(android.graphics.Outline outline) {
        android.graphics.Rect rect = this.mBoundsI;
        float value = this.mRadius;
        outline.setRoundRect(rect, value);
    }

    public float getPadding() {
        return this.mPadding;
    }

    public float getRadius() {
        return this.mRadius;
    }

    public boolean isStateful() {
        android.content.res.ColorStateList colorStateList = this.mTint;
        if (colorStateList == null) {
            android.content.res.ColorStateList colorStateList2 = this.mBackground;
            if (colorStateList2 == null) {
                boolean flag = super.isStateful();
                if (!flag) {
                    return false;
                }
                return true;
            }
            boolean flag2 = colorStateList2.isStateful();
            if (flag2) {
                return true;
            }
            boolean flag3 = super.isStateful();
            if (!flag3) {
                return false;
            }
            return true;
        }
        boolean flag4 = colorStateList.isStateful();
        if (flag4) {
            return true;
        }
        android.content.res.ColorStateList colorStateList3 = this.mBackground;
        if (colorStateList3 == null) {
            boolean flag5 = super.isStateful();
            if (!flag5) {
                return false;
            }
            return true;
        }
        boolean flag6 = colorStateList3.isStateful();
        if (flag6) {
            return true;
        }
        boolean flag7 = super.isStateful();
        if (!flag7) {
            return false;
        }
        return true;
    }

    public void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        this.updateBounds(rect);
    }

    public boolean onStateChange(int[] array) {
        android.content.res.ColorStateList colorStateList = this.mBackground;
        int value = colorStateList.getDefaultColor();
        int value2 = colorStateList.getColorForState(array, value);
        android.graphics.Paint paint = this.mPaint;
        int value3 = paint.getColor();
        if (value2 == value3) {
            if (0 == 0) {
                android.content.res.ColorStateList colorStateList2 = this.mTint;
                if (colorStateList2 == null) {
                    return false;
                }
                android.graphics.PorterDuff.Mode mode = this.mTintMode;
                if (mode == null) {
                    return false;
                }
                android.graphics.PorterDuffColorFilter porterDuffColorFilter = this.createTintFilter(colorStateList2, mode);
                this.mTintFilter = porterDuffColorFilter;
                return true;
            }
            android.graphics.Paint paint2 = this.mPaint;
            paint2.setColor(value2);
            android.content.res.ColorStateList colorStateList3 = this.mTint;
            if (colorStateList3 == null) {
                return false;
            }
            android.graphics.PorterDuff.Mode mode2 = this.mTintMode;
            if (mode2 == null) {
                return false;
            }
            android.graphics.PorterDuffColorFilter porterDuffColorFilter2 = this.createTintFilter(colorStateList3, mode2);
            this.mTintFilter = porterDuffColorFilter2;
            return true;
        }
        if (1 == 0) {
            android.content.res.ColorStateList colorStateList4 = this.mTint;
            if (colorStateList4 == null) {
                return true;
            }
            android.graphics.PorterDuff.Mode mode3 = this.mTintMode;
            if (mode3 == null) {
                return true;
            }
            android.graphics.PorterDuffColorFilter porterDuffColorFilter3 = this.createTintFilter(colorStateList4, mode3);
            this.mTintFilter = porterDuffColorFilter3;
            return true;
        }
        android.graphics.Paint paint3 = this.mPaint;
        paint3.setColor(value2);
        android.content.res.ColorStateList colorStateList5 = this.mTint;
        if (colorStateList5 == null) {
            return true;
        }
        android.graphics.PorterDuff.Mode mode4 = this.mTintMode;
        if (mode4 == null) {
            return true;
        }
        android.graphics.PorterDuffColorFilter porterDuffColorFilter4 = this.createTintFilter(colorStateList5, mode4);
        this.mTintFilter = porterDuffColorFilter4;
        return true;
    }

    public void setAlpha(int value) {
        android.graphics.Paint paint = this.mPaint;
        paint.setAlpha(value);
    }

    public void setColor(android.content.res.ColorStateList colorStateList) {
        this.setBackground(colorStateList);
        this.invalidateSelf();
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.Paint paint = this.mPaint;
        paint.setColorFilter(colorFilter);
    }

    public void setPadding(float value, boolean flag, boolean flag2) {
        float value2 = this.mPadding;
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 != 0) {
            this.mPadding = value;
            this.mInsetForPadding = flag;
            this.mInsetForRadius = flag2;
            this.updateBounds((android.graphics.Rect) null);
            this.invalidateSelf();
            return;
        }
        boolean flag3 = this.mInsetForPadding;
        if (flag3 != flag) {
            this.mPadding = value;
            this.mInsetForPadding = flag;
            this.mInsetForRadius = flag2;
            this.updateBounds((android.graphics.Rect) null);
            this.invalidateSelf();
            return;
        }
        boolean flag4 = this.mInsetForRadius;
        if (flag4 != flag2) {
            this.mPadding = value;
            this.mInsetForPadding = flag;
            this.mInsetForRadius = flag2;
            this.updateBounds((android.graphics.Rect) null);
            this.invalidateSelf();
            return;
        }
    }

    public void setRadius(float value) {
        float value2 = this.mRadius;
        int value3 = (value == value2 ? 0 : value > value2 ? 1 : -1);
        if (value3 != 0) {
            this.mRadius = value;
            this.updateBounds((android.graphics.Rect) null);
            this.invalidateSelf();
            return;
        }
    }

    public void setTintList(android.content.res.ColorStateList colorStateList) {
        this.mTint = colorStateList;
        android.graphics.PorterDuff.Mode mode = this.mTintMode;
        android.graphics.PorterDuffColorFilter porterDuffColorFilter = this.createTintFilter(colorStateList, mode);
        this.mTintFilter = porterDuffColorFilter;
        this.invalidateSelf();
    }

    public void setTintMode(android.graphics.PorterDuff.Mode mode) {
        this.mTintMode = mode;
        android.content.res.ColorStateList colorStateList = this.mTint;
        android.graphics.PorterDuffColorFilter porterDuffColorFilter = this.createTintFilter(colorStateList, mode);
        this.mTintFilter = porterDuffColorFilter;
        this.invalidateSelf();
    }
}
