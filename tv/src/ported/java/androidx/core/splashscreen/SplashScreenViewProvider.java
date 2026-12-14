package androidx.core.splashscreen;

/** SplashScreenViewProvider.kt */
public final class SplashScreenViewProvider {
    private final androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl impl;

    public SplashScreenViewProvider(android.app.Activity ctx) {
        kotlin.jvm.internal.p.f((Object) ctx, "ctx");
        int value = android.os.Build.VERSION.SDK_INT;
        if (value < 31) {
            androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = new androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl(ctx);
            viewImpl.createSplashScreenView();
            this.impl = viewImpl;
            return;
        }
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl31 viewImpl31 = new androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl31(ctx);
        ((androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl) viewImpl31).createSplashScreenView();
        this.impl = viewImpl31;
    }

    public SplashScreenViewProvider(android.window.SplashScreenView platformView, android.app.Activity ctx) {
        this(ctx);
        kotlin.jvm.internal.p.f((Object) platformView, "platformView");
        kotlin.jvm.internal.p.f((Object) ctx, "ctx");
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl31 viewImpl31 = (androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl31) viewImpl;
        viewImpl31.setPlatformView(platformView);
    }

    public final long getIconAnimationDurationMillis() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        return viewImpl.getIconAnimationDurationMillis();
    }

    public final long getIconAnimationStartMillis() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        return viewImpl.getIconAnimationStartMillis();
    }

    public final android.view.View getIconView() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        return viewImpl.getIconView();
    }

    public final android.view.View getView() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        android.view.ViewGroup viewGroup = viewImpl.getSplashScreenView();
        return viewGroup;
    }

    public final void remove() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.impl;
        viewImpl.remove();
    }
}
