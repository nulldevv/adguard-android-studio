package androidx.core.splashscreen;

/** SplashScreen.kt */
public final class SplashScreen$Impl$setOnExitAnimationListener$2 implements android.view.View.OnLayoutChangeListener {
    final androidx.core.splashscreen.SplashScreenViewProvider $splashScreenViewProvider;
    final androidx.core.splashscreen.SplashScreen$Impl this$0;

    public SplashScreen$Impl$setOnExitAnimationListener$2(androidx.core.splashscreen.SplashScreen$Impl impl, androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider) {
        this.this$0 = impl;
        this.$splashScreenViewProvider = splashScreenViewProvider;
    }

    public void onLayoutChange(android.view.View view, int value, int value2, int value3, int value4, int value5, int value6, int value7, int value8) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        boolean flag = view.isAttachedToWindow();
        if (flag) {
            view.removeOnLayoutChangeListener((android.view.View.OnLayoutChangeListener) this);
            androidx.core.splashscreen.SplashScreen$Impl impl = this.this$0;
            androidx.core.splashscreen.SplashScreen$KeepOnScreenCondition keepOnScreenCondition = impl.getSplashScreenWaitPredicate();
            boolean flag2 = keepOnScreenCondition.shouldKeepOnScreen();
            if (flag2) {
                androidx.core.splashscreen.SplashScreen$Impl impl2 = this.this$0;
                androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider = this.$splashScreenViewProvider;
                androidx.core.splashscreen.SplashScreen$Impl.access$setMSplashScreenViewProvider$p(impl2, splashScreenViewProvider);
                return;
            }
            androidx.core.splashscreen.SplashScreen$Impl impl3 = this.this$0;
            androidx.core.splashscreen.SplashScreenViewProvider splashScreenViewProvider2 = this.$splashScreenViewProvider;
            impl3.dispatchOnExitAnimation(splashScreenViewProvider2);
            return;
        }
    }
}
