package androidx.appcompat.graphics.drawable;

/** DrawableContainerCompat.java */
class DrawableContainerCompat$1 implements Runnable {
    final androidx.appcompat.graphics.drawable.DrawableContainerCompat this$0;

    public DrawableContainerCompat$1(androidx.appcompat.graphics.drawable.DrawableContainerCompat drawableContainerCompat) {
        this.this$0 = drawableContainerCompat;
    }

    public void run() {
        androidx.appcompat.graphics.drawable.DrawableContainerCompat drawableContainerCompat = this.this$0;
        drawableContainerCompat.animate(true);
        androidx.appcompat.graphics.drawable.DrawableContainerCompat drawableContainerCompat2 = this.this$0;
        ((android.graphics.drawable.Drawable) drawableContainerCompat2).invalidateSelf();
    }
}
