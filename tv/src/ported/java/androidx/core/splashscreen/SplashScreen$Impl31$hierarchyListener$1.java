package androidx.core.splashscreen;

/** SplashScreen.kt */
public final class SplashScreen$Impl31$hierarchyListener$1 implements android.view.ViewGroup.OnHierarchyChangeListener {
    final android.app.Activity $activity;
    final androidx.core.splashscreen.SplashScreen$Impl31 this$0;

    public SplashScreen$Impl31$hierarchyListener$1(androidx.core.splashscreen.SplashScreen$Impl31 impl31, android.app.Activity activity) {
        this.this$0 = impl31;
        this.$activity = activity;
    }

    public void onChildViewAdded(android.view.View view, android.view.View view2) {
        boolean flag = androidx.core.splashscreen.j.a((Object) view2);
        if (!flag) {
            return;
        }
        androidx.core.splashscreen.SplashScreen$Impl31 impl31 = this.this$0;
        android.window.SplashScreenView splashScreenView = androidx.core.splashscreen.k.a((Object) view2);
        boolean flag2 = impl31.computeDecorFitsWindow(splashScreenView);
        impl31.setMDecorFitWindowInsets(flag2);
        android.app.Activity activity = this.$activity;
        android.view.Window window = activity.getWindow();
        android.view.View view3 = window.getDecorView();
        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view3;
        viewGroup.setOnHierarchyChangeListener((android.view.ViewGroup.OnHierarchyChangeListener) null);
    }

    public void onChildViewRemoved(android.view.View view, android.view.View view2) {

    }
}
