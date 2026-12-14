package androidx.appcompat.graphics.drawable;

/** DrawableContainerCompat.java */
class DrawableContainerCompat$BlockInvalidateCallback implements android.graphics.drawable.Drawable.Callback {
    private android.graphics.drawable.Drawable.Callback mCallback;

    public DrawableContainerCompat$BlockInvalidateCallback() {}

    public void invalidateDrawable(android.graphics.drawable.Drawable drawable) {

    }

    public void scheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable, long value) {
        android.graphics.drawable.Drawable.Callback callback = this.mCallback;
        if (callback == null) {
            return;
        }
        callback.scheduleDrawable(drawable, runnable, value);
    }

    public void unscheduleDrawable(android.graphics.drawable.Drawable drawable, Runnable runnable) {
        android.graphics.drawable.Drawable.Callback callback = this.mCallback;
        if (callback == null) {
            return;
        }
        callback.unscheduleDrawable(drawable, runnable);
    }

    public android.graphics.drawable.Drawable.Callback unwrap() {
        android.graphics.drawable.Drawable.Callback callback = this.mCallback;
        this.mCallback = null;
        return callback;
    }

    public androidx.appcompat.graphics.drawable.DrawableContainerCompat$BlockInvalidateCallback wrap(android.graphics.drawable.Drawable.Callback callback) {
        this.mCallback = callback;
        return this;
    }
}
