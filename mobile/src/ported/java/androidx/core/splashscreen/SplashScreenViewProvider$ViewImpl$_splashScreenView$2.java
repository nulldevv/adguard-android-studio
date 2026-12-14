package androidx.core.splashscreen;

/** SplashScreenViewProvider.kt */
final class SplashScreenViewProvider$ViewImpl$_splashScreenView$2 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl this$0;

    public SplashScreenViewProvider$ViewImpl$_splashScreenView$2(androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl) {
        super(0);
        this.this$0 = viewImpl;
    }

    public final android.view.ViewGroup invokeTyped() {
        androidx.core.splashscreen.SplashScreenViewProvider$ViewImpl viewImpl = this.this$0;
        android.app.Activity activity = viewImpl.getActivity();
        int value = androidx.core.splashscreen.R.layout.splash_screen_view;
        android.view.View view = android.view.View.inflate((android.content.Context) activity, value, (android.view.ViewGroup) null);
        if (view == null) {
            NullPointerException nullPointerException = new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup");
            throw nullPointerException;
        }
        return (android.view.ViewGroup) view;
    }

    public Object invoke() {
        android.view.ViewGroup viewGroup = this.invokeTyped();
        return viewGroup;
    }
}
