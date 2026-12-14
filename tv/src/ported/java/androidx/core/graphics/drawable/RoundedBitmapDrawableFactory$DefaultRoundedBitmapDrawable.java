package androidx.core.graphics.drawable;

/** RoundedBitmapDrawableFactory.java */
class RoundedBitmapDrawableFactory$DefaultRoundedBitmapDrawable extends androidx.core.graphics.drawable.RoundedBitmapDrawable {
    public RoundedBitmapDrawableFactory$DefaultRoundedBitmapDrawable(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        super(resources, bitmap);
    }

    public void gravityCompatApply(int value, int value2, int value3, android.graphics.Rect rect, android.graphics.Rect rect2) {
        androidx.core.view.GravityCompat.apply(value, value2, value3, rect, rect2, 0);
    }

    public boolean hasMipMap() {
        android.graphics.Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return false;
        }
        boolean flag = androidx.core.graphics.BitmapCompat.hasMipMap(bitmap);
        if (!flag) {
            return false;
        }
        return true;
    }

    public void setMipMap(boolean flag) {
        android.graphics.Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return;
        }
        androidx.core.graphics.BitmapCompat.setHasMipMap(bitmap, flag);
        this.invalidateSelf();
    }
}
