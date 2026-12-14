package androidx.core.graphics.drawable;

/** RoundedBitmapDrawable.java */
public abstract class RoundedBitmapDrawable extends android.graphics.drawable.Drawable {
    private static final int DEFAULT_PAINT_FLAGS = 3;
    private boolean mApplyGravity;
    final android.graphics.Bitmap mBitmap;
    private int mBitmapHeight;
    private final android.graphics.BitmapShader mBitmapShader;
    private int mBitmapWidth;
    private float mCornerRadius;
    final android.graphics.Rect mDstRect;
    private final android.graphics.RectF mDstRectF;
    private int mGravity;
    private boolean mIsCircular;
    private final android.graphics.Paint mPaint;
    private final android.graphics.Matrix mShaderMatrix;
    private int mTargetDensity;

    public RoundedBitmapDrawable(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        super();
        this.mTargetDensity = 160;
        this.mGravity = 119;
        android.graphics.Paint paint = new android.graphics.Paint(3);
        this.mPaint = paint;
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        this.mShaderMatrix = matrix;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.mDstRect = rect;
        android.graphics.RectF rectF = new android.graphics.RectF();
        this.mDstRectF = rectF;
        this.mApplyGravity = true;
        if (resources == null) {
            this.mBitmap = bitmap;
            if (bitmap == null) {
                this.mBitmapHeight = -1;
                this.mBitmapWidth = -1;
                this.mBitmapShader = null;
                return;
            }
            this.computeBitmapSize();
            android.graphics.Shader.TileMode tileMode = android.graphics.Shader.TileMode.CLAMP;
            android.graphics.BitmapShader bitmapShader = new android.graphics.BitmapShader(bitmap, tileMode, tileMode);
            this.mBitmapShader = bitmapShader;
            return;
        }
        android.util.DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int value = displayMetrics.densityDpi;
        this.mTargetDensity = value;
        this.mBitmap = bitmap;
        if (bitmap == null) {
            this.mBitmapHeight = -1;
            this.mBitmapWidth = -1;
            this.mBitmapShader = null;
            return;
        }
        this.computeBitmapSize();
        android.graphics.Shader.TileMode tileMode2 = android.graphics.Shader.TileMode.CLAMP;
        android.graphics.BitmapShader bitmapShader2 = new android.graphics.BitmapShader(bitmap, tileMode2, tileMode2);
        this.mBitmapShader = bitmapShader2;
    }

    private void computeBitmapSize() {
        android.graphics.Bitmap bitmap = this.mBitmap;
        int value = this.mTargetDensity;
        int value2 = bitmap.getScaledWidth(value);
        this.mBitmapWidth = value2;
        android.graphics.Bitmap bitmap2 = this.mBitmap;
        int value3 = this.mTargetDensity;
        int value4 = bitmap2.getScaledHeight(value3);
        this.mBitmapHeight = value4;
    }

    private static boolean isGreaterThanZero(float value) {
        int value2 = (value == 0.05000000074505806f ? 0 : value > 0.05000000074505806f ? 1 : -1);
        if (value2 <= 0) {
            return false;
        }
        return true;
    }

    private void updateCircularCornerRadius() {
        int value = this.mBitmapHeight;
        int value2 = this.mBitmapWidth;
        int value3 = Math.min(value, value2);
        int value4 = (value3 / 2);
        float value5 = (float) value4;
        this.mCornerRadius = value5;
    }

    public void draw(android.graphics.Canvas canvas) {
        android.graphics.Bitmap bitmap = this.mBitmap;
        if (bitmap != null) {
            this.updateDstRect();
            android.graphics.Paint paint = this.mPaint;
            android.graphics.Shader shader = paint.getShader();
            if (shader != null) {
                android.graphics.RectF rectF = this.mDstRectF;
                float value = this.mCornerRadius;
                android.graphics.Paint paint2 = this.mPaint;
                canvas.drawRoundRect(rectF, value, value, paint2);
                return;
            }
            android.graphics.Rect rect = this.mDstRect;
            android.graphics.Paint paint3 = this.mPaint;
            canvas.drawBitmap(bitmap, (android.graphics.Rect) null, rect, paint3);
            return;
        }
    }

    public int getAlpha() {
        android.graphics.Paint paint = this.mPaint;
        return paint.getAlpha();
    }

    public final android.graphics.Bitmap getBitmap() {
        return this.mBitmap;
    }

    public android.graphics.ColorFilter getColorFilter() {
        android.graphics.Paint paint = this.mPaint;
        return paint.getColorFilter();
    }

    public float getCornerRadius() {
        return this.mCornerRadius;
    }

    public int getGravity() {
        return this.mGravity;
    }

    public int getIntrinsicHeight() {
        return this.mBitmapHeight;
    }

    public int getIntrinsicWidth() {
        return this.mBitmapWidth;
    }

    public int getOpacity() {
        int value = this.mGravity;
        if (value != 119) {
            return -3;
        }
        boolean flag = this.mIsCircular;
        if (!flag) {
            android.graphics.Bitmap bitmap = this.mBitmap;
            if (bitmap == null) {
                return -3;
            }
            boolean flag2 = bitmap.hasAlpha();
            if (flag2) {
                return -3;
            }
            android.graphics.Paint paint = this.mPaint;
            int value2 = paint.getAlpha();
            if (value2 < 255) {
                return -3;
            }
            float value3 = this.mCornerRadius;
            boolean flag3 = androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero(value3);
            if (!flag3) {
                return -1;
            }
            return -3;
        }
        return -3;
    }

    public final android.graphics.Paint getPaint() {
        return this.mPaint;
    }

    public void gravityCompatApply(int value, int value2, int value3, android.graphics.Rect rect, android.graphics.Rect rect2) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean hasAntiAlias() {
        android.graphics.Paint paint = this.mPaint;
        return paint.isAntiAlias();
    }

    public boolean hasMipMap() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public boolean isCircular() {
        return this.mIsCircular;
    }

    public void onBoundsChange(android.graphics.Rect rect) {
        super.onBoundsChange(rect);
        boolean flag = this.mIsCircular;
        if (!flag) {
            this.mApplyGravity = true;
            return;
        }
        this.updateCircularCornerRadius();
        this.mApplyGravity = true;
    }

    public void setAlpha(int value) {
        android.graphics.Paint paint = this.mPaint;
        int value2 = paint.getAlpha();
        if (value == value2) {
            return;
        }
        android.graphics.Paint paint2 = this.mPaint;
        paint2.setAlpha(value);
        this.invalidateSelf();
    }

    public void setAntiAlias(boolean flag) {
        android.graphics.Paint paint = this.mPaint;
        paint.setAntiAlias(flag);
        this.invalidateSelf();
    }

    public void setCircular(boolean flag) {
        this.mIsCircular = flag;
        this.mApplyGravity = true;
        if (!flag) {
            this.setCornerRadius(0.0f);
            return;
        }
        this.updateCircularCornerRadius();
        android.graphics.Paint paint = this.mPaint;
        android.graphics.BitmapShader bitmapShader = this.mBitmapShader;
        paint.setShader((android.graphics.Shader) bitmapShader);
        this.invalidateSelf();
    }

    public void setColorFilter(android.graphics.ColorFilter colorFilter) {
        android.graphics.Paint paint = this.mPaint;
        paint.setColorFilter(colorFilter);
        this.invalidateSelf();
    }

    public void setCornerRadius(float value) {
        float value2 = this.mCornerRadius;
        int value3 = (value2 == value ? 0 : value2 > value ? 1 : -1);
        if (value3 != 0) {
            this.mIsCircular = false;
            boolean flag = androidx.core.graphics.drawable.RoundedBitmapDrawable.isGreaterThanZero(value);
            if (!flag) {
                android.graphics.Paint paint = this.mPaint;
                paint.setShader((android.graphics.Shader) null);
                this.mCornerRadius = value;
                this.invalidateSelf();
                return;
            }
            android.graphics.Paint paint2 = this.mPaint;
            android.graphics.BitmapShader bitmapShader = this.mBitmapShader;
            paint2.setShader((android.graphics.Shader) bitmapShader);
            this.mCornerRadius = value;
            this.invalidateSelf();
            return;
        }
    }

    public void setDither(boolean flag) {
        android.graphics.Paint paint = this.mPaint;
        paint.setDither(flag);
        this.invalidateSelf();
    }

    public void setFilterBitmap(boolean flag) {
        android.graphics.Paint paint = this.mPaint;
        paint.setFilterBitmap(flag);
        this.invalidateSelf();
    }

    public void setGravity(int value) {
        int value2 = this.mGravity;
        if (value2 == value) {
            return;
        }
        this.mGravity = value;
        this.mApplyGravity = true;
        this.invalidateSelf();
    }

    public void setMipMap(boolean flag) {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
        throw unsupportedOperationException;
    }

    public void setTargetDensity(int value) {
        int value2 = this.mTargetDensity;
        if (value2 == value) {
            return;
        }
        if (value != 0) {
            this.mTargetDensity = value;
            android.graphics.Bitmap bitmap = this.mBitmap;
            if (bitmap == null) {
                this.invalidateSelf();
                return;
            }
            this.computeBitmapSize();
            this.invalidateSelf();
            return;
        }
        this.mTargetDensity = 160;
        android.graphics.Bitmap bitmap2 = this.mBitmap;
        if (bitmap2 == null) {
            this.invalidateSelf();
            return;
        }
        this.computeBitmapSize();
        this.invalidateSelf();
    }

    public void setTargetDensity(android.graphics.Canvas canvas) {
        int value = canvas.getDensity();
        this.setTargetDensity(value);
    }

    public void setTargetDensity(android.util.DisplayMetrics displayMetrics) {
        int value = displayMetrics.densityDpi;
        this.setTargetDensity(value);
    }

    public void updateDstRect() {
        boolean flag = this.mApplyGravity;
        if (!flag) {
            return;
        }
        boolean flag2 = this.mIsCircular;
        if (!flag2) {
            int value = this.mGravity;
            int value2 = this.mBitmapWidth;
            int value3 = this.mBitmapHeight;
            android.graphics.Rect rect = this.getBounds();
            android.graphics.Rect rect2 = this.mDstRect;
            this.gravityCompatApply(value, value2, value3, rect, rect2);
            android.graphics.RectF rectF = this.mDstRectF;
            android.graphics.Rect rect3 = this.mDstRect;
            rectF.set(rect3);
            android.graphics.BitmapShader bitmapShader = this.mBitmapShader;
            if (bitmapShader == null) {
                this.mApplyGravity = false;
                return;
            }
            android.graphics.Matrix matrix = this.mShaderMatrix;
            android.graphics.RectF rectF2 = this.mDstRectF;
            float value4 = rectF2.left;
            float value5 = rectF2.top;
            matrix.setTranslate(value4, value5);
            android.graphics.Matrix matrix2 = this.mShaderMatrix;
            android.graphics.RectF rectF3 = this.mDstRectF;
            float value6 = rectF3.width();
            android.graphics.Bitmap bitmap = this.mBitmap;
            int value7 = bitmap.getWidth();
            float value8 = (float) value7;
            float value9 = (value6 / value8);
            android.graphics.RectF rectF4 = this.mDstRectF;
            float value10 = rectF4.height();
            android.graphics.Bitmap bitmap2 = this.mBitmap;
            int value11 = bitmap2.getHeight();
            float value12 = (float) value11;
            float value13 = (value10 / value12);
            matrix2.preScale(value9, value13);
            android.graphics.BitmapShader bitmapShader2 = this.mBitmapShader;
            android.graphics.Matrix matrix3 = this.mShaderMatrix;
            ((android.graphics.Shader) bitmapShader2).setLocalMatrix(matrix3);
            android.graphics.Paint paint = this.mPaint;
            android.graphics.BitmapShader bitmapShader3 = this.mBitmapShader;
            paint.setShader((android.graphics.Shader) bitmapShader3);
            this.mApplyGravity = false;
            return;
        }
        int value14 = this.mBitmapWidth;
        int value15 = this.mBitmapHeight;
        int value16 = Math.min(value14, value15);
        int value17 = this.mGravity;
        android.graphics.Rect rect4 = this.getBounds();
        android.graphics.Rect rect5 = this.mDstRect;
        this.gravityCompatApply(value17, value16, value16, rect4, rect5);
        android.graphics.Rect rect6 = this.mDstRect;
        int value18 = rect6.width();
        android.graphics.Rect rect7 = this.mDstRect;
        int value19 = rect7.height();
        int value20 = Math.min(value18, value19);
        android.graphics.Rect rect8 = this.mDstRect;
        int value21 = rect8.width();
        int value22 = (value21 - value20);
        int value23 = (value22 / 2);
        int value24 = Math.max(0, value23);
        android.graphics.Rect rect9 = this.mDstRect;
        int value25 = rect9.height();
        int value26 = (value25 - value20);
        int value27 = (value26 / 2);
        int value28 = Math.max(0, value27);
        android.graphics.Rect rect10 = this.mDstRect;
        rect10.inset(value24, value28);
        float value29 = (float) value20;
        float value30 = (value29 * 0.5f);
        this.mCornerRadius = value30;
        android.graphics.RectF rectF5 = this.mDstRectF;
        android.graphics.Rect rect11 = this.mDstRect;
        rectF5.set(rect11);
        android.graphics.BitmapShader bitmapShader4 = this.mBitmapShader;
        if (bitmapShader4 == null) {
            this.mApplyGravity = false;
            return;
        }
        android.graphics.Matrix matrix4 = this.mShaderMatrix;
        android.graphics.RectF rectF6 = this.mDstRectF;
        float value31 = rectF6.left;
        float value32 = rectF6.top;
        matrix4.setTranslate(value31, value32);
        android.graphics.Matrix matrix5 = this.mShaderMatrix;
        android.graphics.RectF rectF7 = this.mDstRectF;
        float value33 = rectF7.width();
        android.graphics.Bitmap bitmap3 = this.mBitmap;
        int value34 = bitmap3.getWidth();
        float value35 = (float) value34;
        float value36 = (value33 / value35);
        android.graphics.RectF rectF8 = this.mDstRectF;
        float value37 = rectF8.height();
        android.graphics.Bitmap bitmap4 = this.mBitmap;
        int value38 = bitmap4.getHeight();
        float value39 = (float) value38;
        float value40 = (value37 / value39);
        matrix5.preScale(value36, value40);
        android.graphics.BitmapShader bitmapShader5 = this.mBitmapShader;
        android.graphics.Matrix matrix6 = this.mShaderMatrix;
        ((android.graphics.Shader) bitmapShader5).setLocalMatrix(matrix6);
        android.graphics.Paint paint2 = this.mPaint;
        android.graphics.BitmapShader bitmapShader6 = this.mBitmapShader;
        paint2.setShader((android.graphics.Shader) bitmapShader6);
        this.mApplyGravity = false;
    }
}
