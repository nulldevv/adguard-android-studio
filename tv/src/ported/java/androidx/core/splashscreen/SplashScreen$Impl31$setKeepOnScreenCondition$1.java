package androidx.core.splashscreen;

/** SplashScreen.kt */
public final class SplashScreen$Impl31$setKeepOnScreenCondition$1 implements android.view.ViewTreeObserver.OnPreDrawListener {
    final android.view.View $contentView;
    final androidx.core.splashscreen.SplashScreen$Impl31 this$0;

    public SplashScreen$Impl31$setKeepOnScreenCondition$1(androidx.core.splashscreen.SplashScreen$Impl31 impl31, android.view.View view) {
        this.this$0 = impl31;
        this.$contentView = view;
    }

    public boolean onPreDraw() {
        androidx.core.splashscreen.SplashScreen$Impl31 impl31 = this.this$0;
        androidx.core.splashscreen.SplashScreen$KeepOnScreenCondition keepOnScreenCondition = ((androidx.core.splashscreen.SplashScreen$Impl) impl31).getSplashScreenWaitPredicate();
        boolean flag = keepOnScreenCondition.shouldKeepOnScreen();
        if (!flag) {
            android.view.View view = this.$contentView;
            android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
            return true;
        }
        return false;
    }
}
