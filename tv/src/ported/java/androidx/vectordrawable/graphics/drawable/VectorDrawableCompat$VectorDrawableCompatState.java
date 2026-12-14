package androidx.vectordrawable.graphics.drawable;

/** VectorDrawableCompat.java */
class VectorDrawableCompat$VectorDrawableCompatState extends android.graphics.drawable.Drawable.ConstantState {
    boolean mAutoMirrored;
    boolean mCacheDirty;
    boolean mCachedAutoMirrored;
    android.graphics.Bitmap mCachedBitmap;
    int mCachedRootAlpha;
    int[] mCachedThemeAttrs;
    android.content.res.ColorStateList mCachedTint;
    android.graphics.PorterDuff.Mode mCachedTintMode;
    int mChangingConfigurations;
    android.graphics.Paint mTempPaint;
    android.content.res.ColorStateList mTint;
    android.graphics.PorterDuff.Mode mTintMode;
    androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer mVPathRenderer;

    public VectorDrawableCompat$VectorDrawableCompatState() {
        super();
        this.mTint = null;
        android.graphics.PorterDuff.Mode mode = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.DEFAULT_TINT_MODE;
        this.mTintMode = mode;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer();
        this.mVPathRenderer = vPathRenderer;
    }

    public VectorDrawableCompat$VectorDrawableCompatState(androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VectorDrawableCompatState vectorDrawableCompatState) {
        super();
        this.mTint = null;
        android.graphics.PorterDuff.Mode mode = androidx.vectordrawable.graphics.drawable.VectorDrawableCompat.DEFAULT_TINT_MODE;
        this.mTintMode = mode;
        if (vectorDrawableCompatState == null) {
            return;
        }
        int value = vectorDrawableCompatState.mChangingConfigurations;
        this.mChangingConfigurations = value;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = vectorDrawableCompatState.mVPathRenderer;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer2 = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer(vPathRenderer);
        this.mVPathRenderer = vPathRenderer2;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer3 = vectorDrawableCompatState.mVPathRenderer;
        android.graphics.Paint paint = vPathRenderer3.mFillPaint;
        if (paint == null) {
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer4 = vectorDrawableCompatState.mVPathRenderer;
            android.graphics.Paint paint2 = vPathRenderer4.mStrokePaint;
            if (paint2 == null) {
                android.content.res.ColorStateList colorStateList = vectorDrawableCompatState.mTint;
                this.mTint = colorStateList;
                android.graphics.PorterDuff.Mode mode2 = vectorDrawableCompatState.mTintMode;
                this.mTintMode = mode2;
                boolean flag = vectorDrawableCompatState.mAutoMirrored;
                this.mAutoMirrored = flag;
                return;
            }
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer5 = this.mVPathRenderer;
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer6 = vectorDrawableCompatState.mVPathRenderer;
            android.graphics.Paint paint3 = vPathRenderer6.mStrokePaint;
            android.graphics.Paint paint4 = new android.graphics.Paint(paint3);
            vPathRenderer5.mStrokePaint = paint4;
            android.content.res.ColorStateList colorStateList2 = vectorDrawableCompatState.mTint;
            this.mTint = colorStateList2;
            android.graphics.PorterDuff.Mode mode3 = vectorDrawableCompatState.mTintMode;
            this.mTintMode = mode3;
            boolean flag2 = vectorDrawableCompatState.mAutoMirrored;
            this.mAutoMirrored = flag2;
            return;
        }
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer7 = vectorDrawableCompatState.mVPathRenderer;
        android.graphics.Paint paint5 = vPathRenderer7.mFillPaint;
        android.graphics.Paint paint6 = new android.graphics.Paint(paint5);
        vPathRenderer2.mFillPaint = paint6;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer8 = vectorDrawableCompatState.mVPathRenderer;
        android.graphics.Paint paint7 = vPathRenderer8.mStrokePaint;
        if (paint7 == null) {
            android.content.res.ColorStateList colorStateList3 = vectorDrawableCompatState.mTint;
            this.mTint = colorStateList3;
            android.graphics.PorterDuff.Mode mode4 = vectorDrawableCompatState.mTintMode;
            this.mTintMode = mode4;
            boolean flag3 = vectorDrawableCompatState.mAutoMirrored;
            this.mAutoMirrored = flag3;
            return;
        }
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer9 = this.mVPathRenderer;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer10 = vectorDrawableCompatState.mVPathRenderer;
        android.graphics.Paint paint8 = vPathRenderer10.mStrokePaint;
        android.graphics.Paint paint9 = new android.graphics.Paint(paint8);
        vPathRenderer9.mStrokePaint = paint9;
        android.content.res.ColorStateList colorStateList4 = vectorDrawableCompatState.mTint;
        this.mTint = colorStateList4;
        android.graphics.PorterDuff.Mode mode5 = vectorDrawableCompatState.mTintMode;
        this.mTintMode = mode5;
        boolean flag4 = vectorDrawableCompatState.mAutoMirrored;
        this.mAutoMirrored = flag4;
    }

    public boolean canReuseBitmap(int value, int value2) {
        android.graphics.Bitmap bitmap = this.mCachedBitmap;
        int value3 = bitmap.getWidth();
        if (value != value3) {
            return false;
        }
        android.graphics.Bitmap bitmap2 = this.mCachedBitmap;
        int value4 = bitmap2.getHeight();
        if (value2 != value4) {
            return false;
        }
        return true;
    }

    public boolean canReuseCache() {
        boolean flag = this.mCacheDirty;
        if (flag) {
            return false;
        }
        android.content.res.ColorStateList colorStateList = this.mCachedTint;
        android.content.res.ColorStateList colorStateList2 = this.mTint;
        if (colorStateList != colorStateList2) {
            return false;
        }
        android.graphics.PorterDuff.Mode mode = this.mCachedTintMode;
        android.graphics.PorterDuff.Mode mode2 = this.mTintMode;
        if (mode != mode2) {
            return false;
        }
        boolean flag2 = this.mCachedAutoMirrored;
        boolean flag3 = this.mAutoMirrored;
        if (flag2 != flag3) {
            return false;
        }
        int value = this.mCachedRootAlpha;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        int value2 = vPathRenderer.getRootAlpha();
        if (value != value2) {
            return false;
        }
        return true;
    }

    public void createCachedBitmapIfNeeded(int value, int value2) {
        android.graphics.Bitmap bitmap = this.mCachedBitmap;
        if (bitmap == null) {
            android.graphics.Bitmap.Config config = android.graphics.Bitmap.Config.ARGB_8888;
            android.graphics.Bitmap bitmap2 = android.graphics.Bitmap.createBitmap(value, value2, config);
            this.mCachedBitmap = bitmap2;
            this.mCacheDirty = true;
            return;
        }
        boolean flag = this.canReuseBitmap(value, value2);
        if (flag) {
            return;
        }
        android.graphics.Bitmap.Config config2 = android.graphics.Bitmap.Config.ARGB_8888;
        android.graphics.Bitmap bitmap3 = android.graphics.Bitmap.createBitmap(value, value2, config2);
        this.mCachedBitmap = bitmap3;
        this.mCacheDirty = true;
    }

    public void drawCachedBitmapWithRootAlpha(android.graphics.Canvas canvas, android.graphics.ColorFilter colorFilter, android.graphics.Rect rect) {
        android.graphics.Paint paint = this.getPaint(colorFilter);
        android.graphics.Bitmap bitmap = this.mCachedBitmap;
        canvas.drawBitmap(bitmap, (android.graphics.Rect) null, rect, paint);
    }

    public int getChangingConfigurations() {
        return this.mChangingConfigurations;
    }

    public android.graphics.Paint getPaint(android.graphics.ColorFilter colorFilter) {
        boolean flag = this.hasTranslucentRoot();
        if (flag) {
            android.graphics.Paint paint = this.mTempPaint;
            if (paint != null) {
                android.graphics.Paint paint2 = this.mTempPaint;
                androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
                int value = vPathRenderer.getRootAlpha();
                paint2.setAlpha(value);
                android.graphics.Paint paint3 = this.mTempPaint;
                paint3.setColorFilter(colorFilter);
                return this.mTempPaint;
            }
            android.graphics.Paint paint4 = new android.graphics.Paint();
            this.mTempPaint = paint4;
            paint4.setFilterBitmap(true);
            android.graphics.Paint paint5 = this.mTempPaint;
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer2 = this.mVPathRenderer;
            int value2 = vPathRenderer2.getRootAlpha();
            paint5.setAlpha(value2);
            android.graphics.Paint paint6 = this.mTempPaint;
            paint6.setColorFilter(colorFilter);
            return this.mTempPaint;
        }
        if (colorFilter != null) {
            android.graphics.Paint paint7 = this.mTempPaint;
            if (paint7 != null) {
                android.graphics.Paint paint8 = this.mTempPaint;
                androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer3 = this.mVPathRenderer;
                int value3 = vPathRenderer3.getRootAlpha();
                paint8.setAlpha(value3);
                android.graphics.Paint paint9 = this.mTempPaint;
                paint9.setColorFilter(colorFilter);
                return this.mTempPaint;
            }
            android.graphics.Paint paint10 = new android.graphics.Paint();
            this.mTempPaint = paint10;
            paint10.setFilterBitmap(true);
            android.graphics.Paint paint11 = this.mTempPaint;
            androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer4 = this.mVPathRenderer;
            int value4 = vPathRenderer4.getRootAlpha();
            paint11.setAlpha(value4);
            android.graphics.Paint paint12 = this.mTempPaint;
            paint12.setColorFilter(colorFilter);
            return this.mTempPaint;
        }
        return null;
    }

    public boolean hasTranslucentRoot() {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        int value = vPathRenderer.getRootAlpha();
        if (value >= 255) {
            return false;
        }
        return true;
    }

    public boolean isStateful() {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        return vPathRenderer.isStateful();
    }

    public android.graphics.drawable.Drawable newDrawable() {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat vectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat(this);
        return vectorDrawableCompat;
    }

    public android.graphics.drawable.Drawable newDrawable(android.content.res.Resources resources) {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat vectorDrawableCompat = new androidx.vectordrawable.graphics.drawable.VectorDrawableCompat(this);
        return vectorDrawableCompat;
    }

    public boolean onStateChanged(int[] array) {
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        boolean flag = vPathRenderer.onStateChanged(array);
        boolean flag2 = this.mCacheDirty;
        boolean flag3 = (flag2 | flag);
        this.mCacheDirty = flag3;
        return flag;
    }

    public void updateCacheStates() {
        android.content.res.ColorStateList colorStateList = this.mTint;
        this.mCachedTint = colorStateList;
        android.graphics.PorterDuff.Mode mode = this.mTintMode;
        this.mCachedTintMode = mode;
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        int value = vPathRenderer.getRootAlpha();
        this.mCachedRootAlpha = value;
        boolean flag = this.mAutoMirrored;
        this.mCachedAutoMirrored = flag;
        this.mCacheDirty = false;
    }

    public void updateCachedBitmap(int value, int value2) {
        android.graphics.Bitmap bitmap = this.mCachedBitmap;
        bitmap.eraseColor(0);
        android.graphics.Bitmap bitmap2 = this.mCachedBitmap;
        android.graphics.Canvas canvas = new android.graphics.Canvas(bitmap2);
        androidx.vectordrawable.graphics.drawable.VectorDrawableCompat$VPathRenderer vPathRenderer = this.mVPathRenderer;
        vPathRenderer.draw(canvas, value, value2, (android.graphics.ColorFilter) null);
    }
}
