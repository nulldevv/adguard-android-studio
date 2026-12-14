package androidx.core.graphics.drawable;

/** RoundedBitmapDrawable21.java */
class RoundedBitmapDrawable21 extends androidx.core.graphics.drawable.RoundedBitmapDrawable {
    public RoundedBitmapDrawable21(android.content.res.Resources resources, android.graphics.Bitmap bitmap) {
        super(resources, bitmap);
    }

    public void getOutline(android.graphics.Outline outline) {
        this.updateDstRect();
        android.graphics.Rect rect = this.mDstRect;
        float value = this.getCornerRadius();
        outline.setRoundRect(rect, value);
    }

    public void gravityCompatApply(int value, int value2, int value3, android.graphics.Rect rect, android.graphics.Rect rect2) {
        android.view.Gravity.apply(value, value2, value3, rect, rect2, 0);
    }

    public boolean hasMipMap() {
        android.graphics.Bitmap bitmap = this.mBitmap;
        if (bitmap == null) {
            return false;
        }
        boolean flag = bitmap.hasMipMap();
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
        bitmap.setHasMipMap(flag);
        this.invalidateSelf();
    }
}
