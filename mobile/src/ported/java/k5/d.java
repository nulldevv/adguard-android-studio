package k5;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final com.adguard.mobile.multikit.common.ui.view.AnimationView e;
    public final android.graphics.drawable.Drawable i;

    public d(com.adguard.mobile.multikit.common.ui.view.AnimationView animationView, android.graphics.drawable.Drawable drawable) {
        this.e = animationView;
        this.i = drawable;
    }

    public final void run() {
        com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = this.e;
        android.graphics.drawable.Drawable drawable = this.i;
        com.adguard.mobile.multikit.common.ui.view.AnimationView$b.a(animationView, drawable);
    }
}
