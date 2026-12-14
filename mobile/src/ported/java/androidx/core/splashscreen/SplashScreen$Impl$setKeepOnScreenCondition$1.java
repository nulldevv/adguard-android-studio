package androidx.core.splashscreen;

/** SplashScreen.kt */
public final class SplashScreen$Impl$setKeepOnScreenCondition$1 implements android.view.ViewTreeObserver.OnPreDrawListener {
    final android.view.View $contentView;
    final androidx.core.splashscreen.SplashScreen$Impl this$0;

    public SplashScreen$Impl$setKeepOnScreenCondition$1(androidx.core.splashscreen.SplashScreen$Impl impl, android.view.View view) {
        this.this$0 = impl;
        this.$contentView = view;
    }

    public boolean onPreDraw() {
        androidx.core.splashscreen.SplashScreen$Impl impl = this.this$0;
        androidx.core.splashscreen.SplashScreen$KeepOnScreenCondition keepOnScreenCondition = impl.getSplashScreenWaitPredicate();
        boolean flag = keepOnScreenCondition.shouldKeepOnScreen();
        if (!flag) {
            android.view.View view = this.$contentView;
            android.view.ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            viewTreeObserver.removeOnPreDrawListener((android.view.ViewTreeObserver.OnPreDrawListener) this);
            androidx.core.splashscreen.SplashScreen$Impl impl2 = this.this$0;
            androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider = androidx.core.splashscreen.SplashScreen$Impl.access$getMSplashScreenViewProvider$p(impl2);
            if (splashScreenViewProvider == null) {
                return true;
            }
            androidx.core.splashscreen.SplashScreen$Impl impl3 = this.this$0;
            impl3.dispatchOnExitAnimation(splashScreenViewProvider);
            return true;
        }
        return false;
    }
}
